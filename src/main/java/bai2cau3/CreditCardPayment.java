package bai2cau3;

public class CreditCardPayment implements Payment {
    @Override
    public double pay(double amount) {
        System.out.println("Thanh toán bằng thẻ tín dụng: " + amount);
        return amount;
    }
}
