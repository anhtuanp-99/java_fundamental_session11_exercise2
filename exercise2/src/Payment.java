// ==================== Payment.java (abstract) ====================
public abstract class Payment {
    protected double amount;  // số tiền thanh toán

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Phương thức trừu tượng – cách thanh toán cụ thể
    public abstract void pay();

    // Phương thức cụ thể – in số tiền
    public void printAmount() {
        System.out.printf("Số tiền giao dịch: %.2f\n", amount);
    }
}