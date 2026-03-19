package bai2cau3;

public class PaypalPayment implements Payment {
    @Override
    public double pay(double amount) {
        System.out.println("Thanh toán bằng PayPal: " + amount);
        return amount;
    }
}
