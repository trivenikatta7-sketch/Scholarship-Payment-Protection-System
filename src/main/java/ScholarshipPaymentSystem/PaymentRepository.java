package ScholarshipPaymentSystem;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    List<Payment> findByStudentId(int studentId);

    boolean existsByTransactionReference(String transactionReference);
}
