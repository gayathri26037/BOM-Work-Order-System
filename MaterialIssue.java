package Manufacturing;

import java.util.Map;

public class MaterialIssue {
    private static int nextId = 1;
    private int id;
    private WorkOrder workOrder;
    private Map<Product, Integer> issuedQty;
    private String warehouseName;

    public MaterialIssue(WorkOrder workOrder, Map<Product, Integer> issuedQty, String warehouseName) {
        this.id = nextId++;
        this.workOrder = workOrder;
        this.issuedQty = issuedQty;
        this.warehouseName = warehouseName;
    }

    public boolean applyTo(Warehouse warehouse) {
        if (warehouse.issueMaterials(issuedQty)) {
            workOrder.getIssued().putAll(issuedQty);
            workOrder.setStatus(WorkOrderStatus.MATERIALS_ISSUED);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "MaterialIssue#" + id + " for WO#" + workOrder.getId() + " from " + warehouseName;
    }
}
