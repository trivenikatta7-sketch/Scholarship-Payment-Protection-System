
package ScholarshipPaymentSystem;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentFraudProfileController {

    private final StudentFraudProfileService profileService;

    public StudentFraudProfileController(
            StudentFraudProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/{studentId}/fraud-profile")
    public Map<String, Long> getFraudProfile(
            @PathVariable int studentId) {

        return profileService.getStudentFraudProfile(studentId);
    }
}

