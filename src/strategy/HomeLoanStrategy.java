package strategy;

import models.Customer;

public class HomeLoanStrategy implements EligibilityStrategy {

    @Override
    public boolean checkEligibility(Customer customer, double loanAmount) {
        return customer.getSalary() >= 50000
                && customer.getCreditScore() >= 750
                && loanAmount <= 5000000;
    }
}