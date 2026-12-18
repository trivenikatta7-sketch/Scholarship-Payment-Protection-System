
package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class StudentFraudProfileService {

    private final FraudAssessmentRepository repository;

    public StudentFraudProfileService(
            FraudAssessmentRepository repository) {
        this.repository = repository;
    }

    public Map<String, Long> getStudentFraudProfile(int studentId) {

        Map<String, Long> profile = new LinkedHashMap<>();

        profile.put("studentId", (long) studentId);

        profile.put("totalFraudAttempts",
                repository.countByStudentId(studentId));

        profile.put("highRiskCases",
                repository.countByStudentIdAndRiskLevel(
                        studentId, "HIGH"));

        profile.put("mediumRiskCases",
                repository.countByStudentIdAndRiskLevel(
                        studentId, "MEDIUM"));

        profile.put("lowRiskCases",
                repository.countByStudentIdAndRiskLevel(
                        studentId, "LOW"));

        profile.put("confirmedFraudCases",
                repository.countByStudentIdAndStatus(
                        studentId, "CONFIRMED_FRAUD"));

        profile.put("pendingCases",
                repository.countByStudentIdAndStatus(
                        studentId, "PENDING"));

        return profile;
    }
}
