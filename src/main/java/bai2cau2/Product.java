package bai2cau2;

public class Product {
    private TaxStrategy taxStrategy;

    // Constructor
    public Product(TaxStrategy taxStrategy) {
        this.taxStrategy = taxStrategy;
    }

    // Có thể đổi strategy runtime
    public void setTaxStrategy(TaxStrategy taxStrategy) {
        this.taxStrategy = taxStrategy;
    }

    public double calculateTotal(double price) {
        return price + taxStrategy.calculateTax(price);
    }
}
