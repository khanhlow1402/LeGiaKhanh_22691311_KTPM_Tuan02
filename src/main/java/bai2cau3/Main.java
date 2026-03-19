package bai2cau3;

public class Main {
    public static void main(String[] args) {

        // Strategy: chọn phương thức thanh toán
        Payment payment = new CreditCardPayment();

        // Decorator: thêm chức năng
        payment = new ProcessingFee(payment);
        payment = new Discount(payment);

        double finalAmount = payment.pay(100);
//        System.out.println("Số tiền cuối: " + finalAmount);

        System.out.println("---- PayPal ----");

        Payment payment2 = new PaypalPayment();
        payment2 = new Discount(new ProcessingFee(payment2));

        double finalAmount2 = payment2.pay(200);
        System.out.println("Số tiền cuối: " + finalAmount2);
    }
}
