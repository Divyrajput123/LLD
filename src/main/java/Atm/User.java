package Atm;

public class User {
    private String userId;
    private String userName;
    private String address;
    private long bankAccountNumber;
    private long atmNumber;
    private long ccv;

    private long currentBalance;

    public long getCurrentBalance() {
        return currentBalance;
    }

    public synchronized void setCurrentBalance(long currentBalance) {
        this.currentBalance = currentBalance;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getBankAccountNumber() {
        return bankAccountNumber;
    }

    public void setBankAccountNumber(long bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public long getAtmNumber() {
        return atmNumber;
    }

    public void setAtmNumber(long atmNumber) {
        this.atmNumber = atmNumber;
    }

    public long getCcv() {
        return ccv;
    }

    public void setCcv(long ccv) {
        this.ccv = ccv;
    }
}
