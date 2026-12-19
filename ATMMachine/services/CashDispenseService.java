package ATMMachine.services;

import ATMMachine.models.ATM;

public interface CashDispenseService {
    void dispenseCash(ATM atm, int amount);
}
