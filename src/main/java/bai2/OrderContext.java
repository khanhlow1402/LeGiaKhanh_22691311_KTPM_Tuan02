package bai2;

public class OrderContext {
    private OrderState state;

    // Constructor
    public OrderContext() {
        this.state = new NewOrderState(); // mặc định
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void process() {
        state.handle(this);
    }
}
