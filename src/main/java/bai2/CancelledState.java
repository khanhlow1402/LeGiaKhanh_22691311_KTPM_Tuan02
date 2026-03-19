package bai2;

public class CancelledState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Hủy: Hủy đơn và hoàn tiền");
    }
}
