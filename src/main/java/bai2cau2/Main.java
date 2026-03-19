package bai2cau2;

public class Main {
    public static void main(String[] args) {

        // VAT
        Product product = new Product(new VATTax());
        System.out.println("VAT: " + product.calculateTotal(1000));

        // Đổi sang ConsumptionTax
        product.setTaxStrategy(new ConsumptionTax());
        System.out.println("Consumption Tax: " + product.calculateTotal(1000));

        // Đổi sang LuxuryTax
        product.setTaxStrategy(new LuxuryTax());
        System.out.println("Luxury Tax: " + product.calculateTotal(1000));
    }
}
