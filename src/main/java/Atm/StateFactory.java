package Atm;

public class StateFactory {

    public static State getState(StateEnum type,Atm atm){
        return switch(type){
            case IDLE -> new Idle(atm);
            case AUTHENTICATED -> new AuthenticatedState(atm,new TransactionManager());
            case NO_CASH -> new NoCashState(atm);
            case CARD_EJECTED -> new CardEjectedState(atm);
            case HAS_ATM -> new HasAtmCard(atm);
        };
    }
}
