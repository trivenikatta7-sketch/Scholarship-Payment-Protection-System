
package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScholarshipApplicationService {

    private final ScholarshipApplicationRepository repository;

    public ScholarshipApplicationService(
            ScholarshipApplicationRepository repository) {
        this.repository = repository;
    }

    public ScholarshipApplication applyForScholarship(
            ScholarshipApplication application) {

        if (application.getAmount() <= 0) {
            throw new RuntimeException(
                    "Scholarship amount must be greater than zero");
        }

        if (application.getScholarshipName() == null ||
                application.getScholarshipName().isBlank()) {
            throw new RuntimeException(
                    "Scholarship name is required");
        }

        return repository.save(application);
    }

    public List<ScholarshipApplication> getAllApplications() {
        return repository.findAll();
    }

    public ScholarshipApplication getApplicationById(int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Application not found"));
    }

    public ScholarshipApplication updateApplicationStatus(
            int id, String status) {

        if (!status.equals("APPROVED") && !status.equals("REJECTED")) {
            throw new RuntimeException("Invalid scholarship status");
        }

        ScholarshipApplication application = getApplicationById(id);

        application.setStatus(status);

        return repository.save(application);
    }
}