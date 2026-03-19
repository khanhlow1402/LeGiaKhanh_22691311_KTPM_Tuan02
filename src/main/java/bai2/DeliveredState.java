package bai2;

public class DeliveredState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Đã giao: Hoàn tất đơn hàng");
    }
}