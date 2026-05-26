package factory;

import models.LoanType;
import strategy.EligibilityStrategy;
import strategy.HomeLoanStrategy;
import strategy.PersonalLoanStrategy;

public class LoanStrategyFactory {

    public static EligibilityStrategy getStrategy(LoanType loanType) {
        switch (loanType) {
            case HOME_LOAN:
                return new HomeLoanStrategy();
            case PERSONAL_LOAN:
                return new PersonalLoanStrategy();
            default:
                throw new IllegalArgumentException("Invalid Loan Type");
        }
    }
}