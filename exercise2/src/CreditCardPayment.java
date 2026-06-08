// ==================== CreditCardPayment.java ====================
public class CreditCardPayment extends Payment implements Refundable {
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng thẻ tín dụng.");
        System.out.println("Số thẻ: " + maskCardNumber(cardNumber));
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền qua thẻ tín dụng.");
        System.out.println("Số tiền hoàn: " + amount);
    }

    private String maskCardNumber(String card) {
        if (card.length() >= 4) {
            return "****-****-****-" + card.substring(card.length() - 4);
        }
        return "****";
    }
}