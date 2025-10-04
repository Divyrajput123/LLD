package Atm;

public class CardEjectedState implements State{
    private Atm atm;

    public CardEjectedState(Atm atm) {
        this.atm = atm;
    }

    @Override public void ejectCard() {
        System.out.println("please take your card");
        atm.setState(StateFactory.getState(StateEnum.IDLE,atm));
    }

}
