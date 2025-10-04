package Atm;

public class HasAtmCard implements State{
    private Atm atm;

    public HasAtmCard(Atm atm) {
        this.atm = atm;
    }

    @Override public void enterPin(long cardNumber,int passCode) {
        boolean b= atm.getBank().getBankUser().stream().anyMatch(p->p.getBankAccountNumber()==cardNumber && p.getCcv()==passCode);
        if (b){
            atm.setState(StateFactory.getState(StateEnum.AUTHENTICATED,atm));
        }
        else {
            System.out.println("Wrong password");
            atm.setState(StateFactory.getState(StateEnum.CARD_EJECTED,atm));
        }
    }
}
