package models;

public class LoanApplication {

    private final int applicationId;
    private final Customer customer;
    private final Document document;
    private final LoanType loanType;
    private LoanStatus status;
    private final double loanAmount;

    public LoanApplication(int applicationId, Customer customer, Document document, LoanType loanType, double loanAmount) {
        this.applicationId = applicationId;
        this.customer = customer;
        this.document = document;
        this.loanType = loanType;
        this.loanAmount = loanAmount;
        this.status = LoanStatus.SUBMITTED;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Document getDocument() {
        return document;
    }

    public LoanType getLoanType() {
        return loanType;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

    public double getLoanAmount() {
        return loanAmount;
    }
}