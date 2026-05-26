package state;

import models.LoanStatus;

public class SubmittedState implements LoanState {

    @Override
    public LoanStatus getStatus() {
        return LoanStatus.SUBMITTED;
    }
}