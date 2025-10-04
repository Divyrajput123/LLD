package Atm;

import java.util.concurrent.atomic.AtomicLong;

public class AuthenticatedState implements State{
    private Atm atm;
    private TransactionManager transactionManager;


    public AuthenticatedState(Atm atm,TransactionManager t) {
        this.atm = atm;
        this.transactionManager=t;
    }

    @Override public int withdraw(long atmNumber,int amount) {
        User e = atm.getBank().getBankUser().stream().filter(p->p.getBankAccountNumber()==atmNumber).findFirst().get();
        if (transactionManager.updateAccountBalance(e,amount,atm.getTotalAmount())){
            atm.setTotalAmount(atm.getTotalAmount()-amount);
            if (atm.getTotalAmount()==0)
                atm.setState(StateFactory.getState(StateEnum.NO_CASH,atm));
            else
                atm.setState(StateFactory.getState(StateEnum.CARD_EJECTED,atm));
        }
            else{
                atm.setState(StateFactory.getState(StateEnum.CARD_EJECTED,atm));
            }
            return (int) e.getCurrentBalance();

    }

    @Override public double checkBalance(long atmNumber) {
        double d= atm.getBank().getBankUser().stream().filter(p->p.getBankAccountNumber()==atmNumber).findFirst().get().getCurrentBalance();
        atm.setState(StateFactory.getState(StateEnum.CARD_EJECTED,atm));
        return d;
    }

}
