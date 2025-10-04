package Atm;

public interface State  {
  default void ejectCard(){

  }

  default int withdraw(long atmNumber, int amount){
    return 0;
  }

  default double checkBalance(long atmNumber){
    return 0;
  }

  default void enterPin(long cardNumber, int passCode){

  }

  default void insertCard(){

  }
}
