// ==================== EWalletPayment.java ====================
public class EWalletPayment extends Payment implements Refundable {
    private String walletId;

    public EWalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán qua ví điện tử.");
        System.out.println("ID ví: " + walletId);
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền qua ví điện tử.");
        System.out.println("Số tiền hoàn: " + amount);
    }
}