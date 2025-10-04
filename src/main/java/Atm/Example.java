package Atm;

import Atm.Atm;
import Atm.Bank;
import Atm.User;

import java.util.List;

public class Example {
    public static void main(String[] args) {
        Bank b = Bank.getBankInstance();
        User u = new User();
        u.setCurrentBalance(1000);
        u.setAtmNumber(12);
        u.setBankAccountNumber(12);
        u.setCcv(12);
        b.setBankUser(List.of(u));
        Atm atm = new Atm();
        atm.setState(StateFactory.getState(StateEnum.IDLE,atm));
        atm.setBank(b);
        atm.setTotalAmount(2000);
        atm.insertCard();
        atm.enterPin(12,12);
//        System.out.println(atm.checkBalance(12));
        System.out.println(atm.withdraw(12,1500));

    }
}
