package Manufacturing;

public class ProductionReport {
    private static int nextId = 1;
    private int id;
    private WorkOrder workOrder;
    private int producedQty;
    private int scrapQty;

    public ProductionReport(WorkOrder workOrder, int producedQty, int scrapQty) {
        this.id = nextId++;
        this.workOrder = workOrder;
        this.producedQty = producedQty;
        this.scrapQty = scrapQty;
    }

    public boolean applyTo(Warehouse warehouse) {
        if (workOrder.getStatus() == WorkOrderStatus.MATERIALS_ISSUED) {
            warehouse.addFinished(workOrder.getProduct(), producedQty);
            workOrder.setStatus(WorkOrderStatus.COMPLETED);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ProductionReport#" + id + " WO#" + workOrder.getId() +
                " Produced: " + producedQty + " Scrap: " + scrapQty;
    }
}
