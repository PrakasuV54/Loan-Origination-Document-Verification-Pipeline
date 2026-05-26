package state;

import models.LoanStatus;

public interface LoanState {

    LoanStatus getStatus();
}