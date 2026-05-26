package strategy;

import models.Customer;

public interface EligibilityStrategy {

    boolean checkEligibility(Customer customer, double loanAmount);
}