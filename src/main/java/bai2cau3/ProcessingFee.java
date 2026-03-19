package bai2cau3;

public class ProcessingFee extends PaymentDecorator {

    public ProcessingFee(Payment payment) {
        super(payment);
    }

    @Override
    public double pay(double amount) {
        amount += 10; // thêm phí
        System.out.println("Thêm phí xử lý 10");
        return payment.pay(amount);
    }
}
