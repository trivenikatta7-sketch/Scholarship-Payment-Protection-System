
package ScholarshipPaymentSystem;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int studentId;
    private int applicationId;
    private double amount;
    private String transactionReference;
    private String status = "PENDING";
    private boolean studentConsent;

    public Payment() {
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public boolean isStudentConsent() {
        return studentConsent;
    }

    public void setStudentConsent(boolean studentConsent) {
        this.studentConsent = studentConsent;

    }

    private int accountHolderStudentId;
    private LocalDateTime consentTimestamp;

    public int getAccountHolderStudentId() {
        return accountHolderStudentId;
    }

    public void setAccountHolderStudentId(int accountHolderStudentId) {
        this.accountHolderStudentId = accountHolderStudentId;

    }

    public LocalDateTime getConsentTimestamp() {
        return consentTimestamp;
    }

    public void setConsentTimestamp(LocalDateTime consentTimestamp) {
        this.consentTimestamp = consentTimestamp;
    }
}

