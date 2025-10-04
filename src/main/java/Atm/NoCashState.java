package Atm;

public class NoCashState implements State{
    private Atm atm;
    private Bank bank;

    public NoCashState(Atm atm, Bank bank) {
        this.atm = atm;
        this.bank = bank;
    }

    public NoCashState(Atm atm) {
        this.atm = atm;
    }
    @Override public void ejectCard() {
        System.out.println("There is no cash in atm,take your card");
        atm.setState(StateFactory.getState(StateEnum.IDLE,atm));
    }

}
