// Name: Gerrard Noah | Student ID: 22445044 | Question 1
public class MoMoWallet {
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    private static final double DAILY_WITHDRAWAL_LIMIT = 5000.00;

    public MoMoWallet(String ownerName, String phoneNumber, String pin, double openingBalance) {
        if (ownerName == null || ownerName.isBlank()) throw new IllegalArgumentException("Owner name is required.");
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        if (pin == null || !pin.matches("\\d{4}")) throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        if (!isValidAmount(openingBalance) && openingBalance != 0) throw new IllegalArgumentException("Invalid opening balance.");
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = openingBalance;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) return false;
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (enteredPin == null || !pin.equals(enteredPin)) return false;
        if (!isValidAmount(amount) || amount > balance) return false;
        if (withdrawnToday + amount > DAILY_WITHDRAWAL_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
        if (recipient == null || recipient == this) return false;
        if (!withdraw(amount, enteredPin)) return false;
        if (!recipient.deposit(amount)) {
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !pin.equals(oldPin)) return false;
        if (newPin == null || !newPin.matches("\\d{4}") || newPin.equals(pin)) return false;
        pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhoneNumber() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhoneNumber() + "): GHS " + String.format("%.2f", balance);
    }
}
