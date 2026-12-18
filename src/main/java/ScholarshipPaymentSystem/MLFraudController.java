
package ScholarshipPaymentSystem;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/ml")
public class MLFraudController {

    private final MLFraudPredictionService predictionService;

    public MLFraudController(MLFraudPredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping("/predict")
    public Map<String, String> predict(
            @RequestBody Map<String, Object> request) throws Exception {

        double amount = Double.parseDouble(
                request.get("amount").toString());

        boolean consent = Boolean.parseBoolean(
                request.get("studentConsent").toString());

        boolean sameAccount = Boolean.parseBoolean(
                request.get("sameAccount").toString());

        int previousAttempts = Integer.parseInt(
                request.get("previousAttempts").toString());

        String prediction = predictionService.predictFraud(
                amount, consent, sameAccount, previousAttempts);

        return Map.of("prediction", prediction);
    }
}
