package state;

import models.LoanStatus;

public class VerifiedState implements LoanState {

    @Override
    public LoanStatus getStatus() {
        return LoanStatus.VERIFIED;
    }
}