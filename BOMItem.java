package Manufacturing;

public class BOMItem {
    private Product component;
    private int qtyPerUnit;

    public BOMItem(Product component, int qtyPerUnit) {
        this.component = component;
        this.qtyPerUnit = qtyPerUnit;
    }

    public Product getComponent() { return component; }
    public int getQtyPerUnit() { return qtyPerUnit; }
}
