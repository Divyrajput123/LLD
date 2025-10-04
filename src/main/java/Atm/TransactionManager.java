package Atm;

public class TransactionManager {

    public boolean updateAccountBalance(User e,long amount,long totalAmount){
        if (e.getCurrentBalance()>=amount && amount<=totalAmount) {
            e.setCurrentBalance(e.getCurrentBalance() - amount);
            return true;
        }
        else{
            System.out.println("Insufficient balance");
            return false;
        }
    }
}
