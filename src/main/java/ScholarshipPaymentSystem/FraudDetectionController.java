
package ScholarshipPaymentSystem;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/fraud")
public class FraudDetectionController {

    private final FraudDetectionService fraudDetectionService;

    public FraudDetectionController(
            FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService = fraudDetectionService;
    }

    @GetMapping("/assessments")
    public List<FraudAssessment> getAllAssessments() {
        return fraudDetectionService.getAllAssessments();
    }

    @GetMapping("/student/{studentId}")
    public List<FraudAssessment> getAssessmentsByStudentId(
            @PathVariable int studentId) {
        return fraudDetectionService.getAssessmentsByStudentId(studentId);
    }

    @GetMapping("/risk/{riskLevel}")
    public List<FraudAssessment> getAssessmentsByRiskLevel(
            @PathVariable String riskLevel) {
        return fraudDetectionService.getAssessmentsByRiskLevel(riskLevel);
    }
}
