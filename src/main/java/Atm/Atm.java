package Atm;

public class Atm {
    private State state;
    private long totalAmount;

    private Bank bank;

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    public Atm() {

    }

    public Atm(State state, long totalAmount, Bank bank) {
        this.state = state;
        this.totalAmount = totalAmount;
        this.bank = bank;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }



    public int withdraw(long atmNumber, int amount) {
        return state.withdraw(atmNumber, amount);
    }


    public double checkBalance(long atmNumber){
      return state.checkBalance(atmNumber);
    }

    public void insertCard(){
        System.out.println("Please Insert your atm card");
        state.insertCard();
    }

    public void enterPin(long cardNo,int pin){
        System.out.println("Please Enter your atm pin");
        state.enterPin(cardNo,pin);
    }



}
