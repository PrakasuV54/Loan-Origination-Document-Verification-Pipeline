package models;

public class Document {

    private final String panNumber;
    private final boolean salarySlipSubmitted;

    public Document(String panNumber, boolean salarySlipSubmitted) {
        this.panNumber = panNumber;
        this.salarySlipSubmitted = salarySlipSubmitted;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public boolean isSalarySlipSubmitted() {
        return salarySlipSubmitted;
    }
}