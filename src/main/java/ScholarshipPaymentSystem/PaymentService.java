package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment recordPayment(Payment payment) {

        if (payment.getAmount() <= 0) {
            throw new RuntimeException("Payment amount must be greater than zero");
        }

        if (!payment.isStudentConsent()) {
            throw new RuntimeException("Student consent is required");
        }

        if (payment.getStudentId() != payment.getAccountHolderStudentId()) {
            throw new RuntimeException("Third-party account detected. Payment rejected.");
        }

        if (paymentRepository.existsByTransactionReference(payment.getTransactionReference())) {
            throw new RuntimeException("Duplicate transaction reference");
        }

        payment.setConsentTimestamp(java.time.LocalDateTime.now());

        payment.setStatus("COMPLETED");
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(int id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public List<Payment> getPaymentsByStudentId(int studentId) {
        return paymentRepository.findByStudentId(studentId);
    }
}