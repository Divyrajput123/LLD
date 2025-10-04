package Atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bank {
    private static volatile Bank bank;
    private String bankName;
    private String address;

    private String bankId;

    private List<User> bankUser;

    private Bank(){

    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public List<User> getBankUser() {
        return Collections.unmodifiableList(bankUser);
    }

    public void setBankUser(List<User> bankUser) {
        this.bankUser = bankUser;
    }

    public static Bank getBankInstance(){
        if(bank!=null)
            return bank;
            synchronized (Bank.class) {
                if (bank==null)
                bank = new Bank();
            }
        return bank;

    }
}
