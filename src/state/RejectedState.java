package state;

import models.LoanStatus;

public class RejectedState implements LoanState {

    @Override
    public LoanStatus getStatus() {
        return LoanStatus.REJECTED;
    }
}