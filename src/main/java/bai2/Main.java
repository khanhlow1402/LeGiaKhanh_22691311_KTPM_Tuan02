package bai2;

public class Main {
    public static void main(String[] args) {
        OrderContext order = new OrderContext();

        // Luồng bình thường
        order.process(); // New -> Processing
        order.process(); // Processing -> Delivered
        order.process(); // Delivered

        System.out.println("---- Cancel ----");

        // Trường hợp hủy
        OrderContext order2 = new OrderContext();
        order2.setState(new CancelledState());
        order2.process();
    }
}
