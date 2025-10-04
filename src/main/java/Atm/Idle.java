package Atm;

public class Idle implements State{
    private Atm atm;

    public Idle(Atm atm) {
        this.atm = atm;
    }

    public Idle() {

    }

    @Override public void insertCard() {
        System.out.println("Inserting your card");
        atm.setState(StateFactory.getState(StateEnum.HAS_ATM,atm));
        System.out.println("Card inserted");
    }
}
