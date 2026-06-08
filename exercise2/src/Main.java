// ==================== Main.java (kiểm thử) ====================
public class Main {
    public static void main(String[] args) {
        // Tạo mảng Payment chứa các đối tượng thanh toán khác nhau
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(250_000);
        payments[1] = new CreditCardPayment(1_200_000, "1234-5678-9012-3456");
        payments[2] = new EWalletPayment(89_000, "wallet_abc123");

        System.out.println("========== DANH SÁCH THANH TOÁN ==========");
        for (Payment p : payments) {
            p.pay();                     // gọi phương thức thanh toán của từng loại
            System.out.println("-----------------------------------");
        }

        System.out.println("\n========== HOÀN TIỀN (CHO CÁC GD CÓ REFUND) ==========");
        for (Payment p : payments) {
            if (p instanceof Refundable) {
                ((Refundable) p).refund();
                System.out.println("---");
            }
        }
    }
}