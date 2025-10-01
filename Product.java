package Manufacturing;

import java.util.Objects;

public class Product {
    private String sku;
    private String name;
    private String description;
    private double unitCost;

    public Product(String sku, String name, String description, double unitCost) {
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.unitCost = unitCost;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getUnitCost() { return unitCost; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return sku.equals(product.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return name + " [" + sku + "]";
    }
}
