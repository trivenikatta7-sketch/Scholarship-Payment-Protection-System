

package ScholarshipPaymentSystem;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/admin/reports")
public class FraudReportController {

    private final FraudReportService fraudReportService;

    public FraudReportController(
            FraudReportService fraudReportService) {
        this.fraudReportService = fraudReportService;
    }

    @GetMapping("/fraud")
    public Map<String, Long> getFraudReport() {
        return fraudReportService.generateFraudReport();
    }
}
