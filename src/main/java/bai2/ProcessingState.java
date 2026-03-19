package bai2;

public class ProcessingState implements OrderState {
    @Override
    public void handle(OrderContext context) {
        System.out.println("Đang xử lý: Đóng gói và vận chuyển");
        context.setState(new DeliveredState());
    }
}
