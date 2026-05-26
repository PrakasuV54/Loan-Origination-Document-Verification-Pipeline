package state;

import models.LoanStatus;

public class ApprovedState implements LoanState {

    @Override
    public LoanStatus getStatus() {
        return LoanStatus.APPROVED;
    }
}