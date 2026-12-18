
package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class FraudReportService {

    private final FraudAssessmentRepository repository;

    public FraudReportService(FraudAssessmentRepository repository) {
        this.repository = repository;
    }

    public Map<String, Long> generateFraudReport() {

        Map<String, Long> report = new LinkedHashMap<>();

        report.put("totalFraudAttempts", repository.count());

        report.put("highRiskCases",
                repository.countByRiskLevel("HIGH"));

        report.put("mediumRiskCases",
                repository.countByRiskLevel("MEDIUM"));

        report.put("lowRiskCases",
                repository.countByRiskLevel("LOW"));

        report.put("pendingCases",
                repository.countByStatus("PENDING"));

        report.put("reviewedCases",
                repository.countByStatus("REVIEWED"));

        report.put("confirmedFraudCases",
                repository.countByStatus("CONFIRMED_FRAUD"));

        return report;
    }
}

