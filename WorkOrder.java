package Manufacturing;

import java.util.*;

public class WorkOrder {
    private static int nextId = 1;
    private int id;
    private Product product;
    private int quantity;
    private WorkOrderStatus status;
    private Map<Product, Integer> reserved;
    private Map<Product, Integer> issued;

    public WorkOrder(Product product, int quantity) {
        this.id = nextId++;
        this.product = product;
        this.quantity = quantity;
        this.status = WorkOrderStatus.CREATED;
        this.reserved = new HashMap<>();
        this.issued = new HashMap<>();
    }

    public int getId() { return id; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public WorkOrderStatus getStatus() { return status; }
    public void setStatus(WorkOrderStatus status) { this.status = status; }
    public Map<Product, Integer> getReserved() { return reserved; }
    public Map<Product, Integer> getIssued() { return issued; }

    @Override
    public String toString() {
        return "WO#" + id + " - " + product.getName() + " x " + quantity + " [" + status + "]";
    }
}
