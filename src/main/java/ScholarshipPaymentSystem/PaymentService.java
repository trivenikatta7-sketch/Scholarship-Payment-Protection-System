
package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final FraudDetectionService fraudDetectionService;
    private final MLFraudPredictionService mlFraudPredictionService;
    private final FraudAssessmentRepository fraudAssessmentRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            FraudDetectionService fraudDetectionService,
            MLFraudPredictionService mlFraudPredictionService,
            FraudAssessmentRepository fraudAssessmentRepository) {

        this.paymentRepository = paymentRepository;
        this.fraudDetectionService = fraudDetectionService;
        this.mlFraudPredictionService = mlFraudPredictionService;
        this.fraudAssessmentRepository = fraudAssessmentRepository;
    }

    public Payment recordPayment(Payment payment) {

        if (payment.getAmount() <= 0) {
            throw new RuntimeException(
                    "Payment amount must be greater than zero");
        }

        if (!payment.isStudentConsent()) {
            fraudDetectionService.recordRejectedAttempt(
                    payment, "Missing student consent", 50);
            throw new RuntimeException(
                    "Student consent is required. Suspicious attempt recorded.");
        }

        if (payment.getStudentId()
                != payment.getAccountHolderStudentId()) {

            fraudDetectionService.recordRejectedAttempt(
                    payment, "Third-party account detected", 40);

            throw new RuntimeException(
                    "Third-party account detected. Suspicious attempt recorded.");
        }

        if (paymentRepository.existsByTransactionReference(
                payment.getTransactionReference())) {

            fraudDetectionService.recordRejectedAttempt(
                    payment, "Duplicate transaction reference", 50);

            throw new RuntimeException(
                    "Duplicate transaction reference. Suspicious attempt recorded.");
        }

        int previousAttempts = (int)
                fraudAssessmentRepository.countByStudentIdAndStatus(
                        payment.getStudentId(), "CONFIRMED_FRAUD");

        String prediction;

        try {
            prediction = mlFraudPredictionService.predictFraud(
                    payment.getAmount(),
                    payment.isStudentConsent(),
                    true,
                    previousAttempts);
        } catch (Exception e) {
            throw new RuntimeException(
                    "ML fraud prediction failed", e);
        }

        if ("FRAUD".equals(prediction)) {
            fraudDetectionService.recordRejectedAttempt(
                    payment,
                    "ML model predicted fraud",
                    50);

            throw new RuntimeException(
                    "ML model detected a suspicious payment. Attempt recorded.");
        }

        payment.setConsentTimestamp(LocalDateTime.now());
        payment.setStatus("COMPLETED");

        Payment savedPayment = paymentRepository.save(payment);

        fraudDetectionService.assessPayment(savedPayment);

        return savedPayment;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(int id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));
    }

    public List<Payment> getPaymentsByStudentId(int studentId) {
        return paymentRepository.findByStudentId(studentId);
    }
}
