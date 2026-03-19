package bai2;

interface OrderService {
    void process();
}

class BasicOrderService implements OrderService {
    public void process() {
        System.out.println("Thực hiện đơn hàng");
    }
}

abstract class OrderDecorator implements OrderService {
    protected OrderService service;

    public OrderDecorator(OrderService service) {
        this.service = service;
    }
}

class LoggingDecorator extends OrderDecorator {
    public LoggingDecorator(OrderService service) {
        super(service);
    }

    public void process() {
        System.out.println("Log trước khi xử lý");
        service.process();
    }
}