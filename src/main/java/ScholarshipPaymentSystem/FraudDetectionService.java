

package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class FraudDetectionService {

    private final FraudAssessmentRepository repository;
    private final NotificationService notificationService;

    public FraudDetectionService(
            FraudAssessmentRepository repository,
            NotificationService notificationService) {
        this.repository = repository;
        this.notificationService = notificationService;
    }

    private long countPreviousSuspiciousAttempts(int studentId) {
        return repository.findByStudentId(studentId)
                .stream()
                .filter(a -> a.getRiskScore() > 0)
                .count();
    }

    public FraudAssessment assessPayment(Payment payment) {

        int score = 0;
        List<String> reasons = new ArrayList<>();

        if (!payment.isStudentConsent()) {
            score += 50;
            reasons.add("Missing student consent");
        }

        if (payment.getStudentId()
                != payment.getAccountHolderStudentId()) {
            score += 40;
            reasons.add("Third-party account detected");
        }

        if (payment.getAmount() > 50000) {
            score += 20;
            reasons.add("Unusually high payment amount");
        }

        if (score > 0 &&
                countPreviousSuspiciousAttempts(payment.getStudentId()) >= 2) {
            score += 30;
            reasons.add("Repeated suspicious attempts detected");
        }

        FraudAssessment assessment = new FraudAssessment();

        assessment.setPaymentId(payment.getId());
        assessment.setStudentId(payment.getStudentId());
        assessment.setTransactionReference(
                payment.getTransactionReference());
        assessment.setRiskScore(Math.min(score, 100));

        if (score >= 50) {
            assessment.setRiskLevel("HIGH");
        } else if (score >= 20) {
            assessment.setRiskLevel("MEDIUM");
        } else {
            assessment.setRiskLevel("LOW");
        }

        assessment.setReasons(
                reasons.isEmpty()
                        ? "No suspicious activity detected"
                        : String.join(", ", reasons));

        assessment.setDetectedAt(LocalDateTime.now());

        FraudAssessment saved = repository.save(assessment);

        if ("HIGH".equals(saved.getRiskLevel())) {
            notificationService.sendNotification(
                    payment.getStudentId(),
                    "HIGH RISK payment detected: "
                            + payment.getTransactionReference());
        }

        return saved;
    }

    public FraudAssessment recordRejectedAttempt(
            Payment payment, String reason, int score) {

        if (countPreviousSuspiciousAttempts(payment.getStudentId()) >= 2) {
            score += 30;
            reason += ", Repeated suspicious attempts detected";
        }

        FraudAssessment assessment = new FraudAssessment();

        assessment.setPaymentId(0);
        assessment.setStudentId(payment.getStudentId());
        assessment.setTransactionReference(
                payment.getTransactionReference());
        assessment.setRiskScore(Math.min(score, 100));
        assessment.setRiskLevel(
                score >= 50 ? "HIGH" : "MEDIUM");
        assessment.setReasons(reason);
        assessment.setDetectedAt(LocalDateTime.now());

        FraudAssessment saved = repository.save(assessment);

        if ("HIGH".equals(saved.getRiskLevel())) {
            notificationService.sendNotification(
                    payment.getStudentId(),
                    "Suspicious payment attempt detected: " + reason);
        }

        return saved;
    }

    public List<FraudAssessment> getAllAssessments() {
        return repository.findAll();
    }

    public List<FraudAssessment> getAssessmentsByStudentId(int studentId) {
        return repository.findByStudentId(studentId);
    }

    public List<FraudAssessment> getAssessmentsByRiskLevel(String riskLevel) {
        return repository.findByRiskLevel(riskLevel.toUpperCase());
    }

    public FraudAssessment updateAssessmentStatus(int id, String status) {

        FraudAssessment assessment = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Fraud assessment not found"));

        if (!status.equals("REVIEWED")
                && !status.equals("CONFIRMED_FRAUD")
                && !status.equals("PENDING")) {
            throw new RuntimeException("Invalid fraud assessment status");
        }

        assessment.setStatus(status);
        return repository.save(assessment);
    }

    public List<FraudAssessment> getAssessmentsByStatus(String status) {
        return repository.findByStatus(status.toUpperCase());
    }
}
