
package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AdminDashboardService {

    private final FraudAssessmentRepository repository;

    public AdminDashboardService(
            FraudAssessmentRepository repository) {
        this.repository = repository;
    }

    public Map<String, Long> getFraudStatistics() {

        Map<String, Long> statistics = new LinkedHashMap<>();

        statistics.put("totalCases", repository.count());

        statistics.put("highRiskCases",
                repository.countByRiskLevel("HIGH"));

        statistics.put("mediumRiskCases",
                repository.countByRiskLevel("MEDIUM"));

        statistics.put("lowRiskCases",
                repository.countByRiskLevel("LOW"));

        statistics.put("pendingCases",
                repository.countByStatus("PENDING"));

        statistics.put("reviewedCases",
                repository.countByStatus("REVIEWED"));

        statistics.put("confirmedFraudCases",
                repository.countByStatus("CONFIRMED_FRAUD"));

        statistics.put("mlFraudPredictionCases",
                repository.findAll().stream()
                        .filter(a -> a.getReasons() != null &&
                                a.getReasons().contains("ML model"))
                        .count());

        return statistics;
    }
}
