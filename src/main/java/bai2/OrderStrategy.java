package bai2;

interface OrderStrategy {
    void execute();
}

class ProcessOrderStrategy implements OrderStrategy {
    public void execute() {
        System.out.println("Xử lý đơn hàng...");
    }
}

class RefundStrategy implements OrderStrategy {
    public void execute() {
        System.out.println("Hoàn tiền...");
    }
}
