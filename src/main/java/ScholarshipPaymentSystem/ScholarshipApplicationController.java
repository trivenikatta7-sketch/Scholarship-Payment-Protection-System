
package ScholarshipPaymentSystem;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/applications")
public class ScholarshipApplicationController {

    private final ScholarshipApplicationService service;

    public ScholarshipApplicationController(
            ScholarshipApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ScholarshipApplication applyForScholarship(
            @RequestBody ScholarshipApplication application) {
        return service.applyForScholarship(application);
    }

    @GetMapping
    public List<ScholarshipApplication> getAllApplications() {
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public ScholarshipApplication getApplicationById(
            @PathVariable int id) {
        return service.getApplicationById(id);
    }

    @PutMapping("/{id}/status")
    public ScholarshipApplication updateApplicationStatus(
            @PathVariable int id,
            @RequestParam String status) {

        return service.updateApplicationStatus(id, status);
    }
}