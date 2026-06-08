public class Product {
    private String name;
    private double unitPrice;
    private String unit;
    private double quantity;

    public Product(String name, double unitPrice, String unit, double quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.unit = unit;
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    @Override
    public String toString() {
        return name + ";" + unitPrice + ";" + unit + ";" + quantity;
    }
}
