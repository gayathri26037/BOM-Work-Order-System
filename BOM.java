package Manufacturing;

import java.util.*;

public class BOM {
    private Product finishedProduct;
    private List<BOMItem> items;

    public BOM(Product finishedProduct) {
        this.finishedProduct = finishedProduct;
        this.items = new ArrayList<>();
    }

    public void addItem(BOMItem item) {
        items.add(item);
    }

    public List<BOMItem> getItems() {
        return items;
    }

    public Map<Product, Integer> getRequiredComponents(int qty) {
        Map<Product, Integer> required = new HashMap<>();
        for (BOMItem i : items) {
            required.put(i.getComponent(), i.getQtyPerUnit() * qty);
        }
        return required;
    }

    public Product getFinishedProduct() {
        return finishedProduct;
    }
}
