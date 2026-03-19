package bai2cau3;

public class Discount extends PaymentDecorator {

    public Discount(Payment payment) {
        super(payment);
    }

    @Override
    public double pay(double amount) {
        amount -= 20; // giảm giá
        System.out.println("Giảm giá 20");
        return payment.pay(amount);
    }
}
