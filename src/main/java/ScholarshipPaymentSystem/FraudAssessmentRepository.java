
package ScholarshipPaymentSystem;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FraudAssessmentRepository
        extends JpaRepository<FraudAssessment, Integer> {

    List<FraudAssessment> findByStudentId(int studentId);

    List<FraudAssessment> findByPaymentId(int paymentId);

    List<FraudAssessment> findByRiskLevel(String riskLevel);

    List<FraudAssessment> findByStatus(String status);

    long countByRiskLevel(String riskLevel);

    long countByStatus(String status);
}
