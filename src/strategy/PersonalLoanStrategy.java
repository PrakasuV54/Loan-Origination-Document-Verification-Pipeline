package strategy;

import models.Customer;

public class PersonalLoanStrategy implements EligibilityStrategy {

    @Override
    public boolean checkEligibility(Customer customer, double loanAmount) {
        return customer.getSalary() >= 30000
                && customer.getCreditScore() >= 650
                && loanAmount <= 1000000;
    }
}