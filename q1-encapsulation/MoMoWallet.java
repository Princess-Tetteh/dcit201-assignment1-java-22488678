/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 1 - Encapsulation
 */


public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.00;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
       
        if (!phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Invalid phone number format. It should start with '0' followed by 9 digits.");
        }

        if (!pin.matches("\\d{4}")){
            throw new IllegalArgumentException("Invalid PIN format. It should be a 4-digit number.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount){

        if (amount <= 0) {
            return false;
        }
        
        balance = balance + amount;
        transactionCount++;

        return true;
    }

    public boolean withdraw(double amount, String pin){

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT) {
            return false;
        }

        if (amount > balance){
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;

        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (!withdraw(amount, pin)) {
            return false;
        }

        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (!newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS "
                + String.format("%.2f", balance);
    }


}