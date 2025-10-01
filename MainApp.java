package Manufacturing;

import java.util.*;

public class MainApp {
    private static Map<String, Product> products = new HashMap<>();
    private static Map<Product, BOM> boms = new HashMap<>();
    private static List<WorkOrder> workOrders = new ArrayList<>();
    private static Warehouse warehouse = new Warehouse("Main Warehouse");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n==== Manufacturing System ====");
            System.out.println("1. Add Product");
            System.out.println("2. Define BOM");
            System.out.println("3. Create Work Order");
            System.out.println("4. Issue Materials");
            System.out.println("5. Report Production");
            System.out.println("6. Stock Summary");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addProduct(sc); break;
                case 2: defineBOM(sc); break;
                case 3: createWorkOrder(sc); break;
                case 4: issueMaterials(sc); break;
                case 5: reportProduction(sc); break;
                case 6: warehouse.showStock(); break;
            }
        } while (choice != 0);
    }

    private static void addProduct(Scanner sc) {
        System.out.print("Enter SKU: ");
        String sku = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Description: ");
        String desc = sc.next();
        System.out.print("Enter Unit Cost: ");
        double cost = sc.nextDouble();
        Product p = new Product(sku, name, desc, cost);
        products.put(sku, p);
        warehouse.addStock(p, 100); // default stock for components
        System.out.println("Product added: " + p);
    }

    private static void defineBOM(Scanner sc) {
        System.out.print("Enter Finished Product SKU: ");
        String sku = sc.next();
        Product fp = products.get(sku);
        if (fp == null) { System.out.println("Product not found!"); return; }
        BOM bom = new BOM(fp);
        System.out.print("How many components? ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Component SKU: ");
            String csku = sc.next();
            Product comp = products.get(csku);
            System.out.print("Qty per Unit: ");
            int q = sc.nextInt();
            bom.addItem(new BOMItem(comp, q));
        }
        boms.put(fp, bom);
        System.out.println("BOM defined for " + fp);
    }

    private static void createWorkOrder(Scanner sc) {
        System.out.print("Enter Product SKU: ");
        String sku = sc.next();
        Product p = products.get(sku);
        if (p == null || !boms.containsKey(p)) {
            System.out.println("Product or BOM not found!");
            return;
        }
        System.out.print("Enter Quantity: ");
        int q = sc.nextInt();
        WorkOrder wo = new WorkOrder(p, q);
        BOM bom = boms.get(p);
        Map<Product, Integer> req = bom.getRequiredComponents(q);
        if (warehouse.reserveMaterials(req)) {
            wo.getReserved().putAll(req);
            wo.setStatus(WorkOrderStatus.MATERIALS_RESERVED);
            workOrders.add(wo);
            System.out.println("Created " + wo);
        } else {
            System.out.println("Not enough stock to reserve materials!");
        }
    }

    private static void issueMaterials(Scanner sc) {
        listWorkOrders();
        System.out.print("Enter Work Order ID: ");
        int id = sc.nextInt();
        WorkOrder wo = findWorkOrder(id);
        if (wo == null) return;
        if (wo.getStatus() != WorkOrderStatus.MATERIALS_RESERVED) {
            System.out.println("Work Order not ready for issue!");
            return;
        }
        MaterialIssue mi = new MaterialIssue(wo, wo.getReserved(), "Main Warehouse");
        if (mi.applyTo(warehouse)) {
            System.out.println("Issued materials: " + mi);
        } else {
            System.out.println("Issue failed!");
        }
    }

    private static void reportProduction(Scanner sc) {
        listWorkOrders();
        System.out.print("Enter Work Order ID: ");
        int id = sc.nextInt();
        WorkOrder wo = findWorkOrder(id);
        if (wo == null) return;
        if (wo.getStatus() != WorkOrderStatus.MATERIALS_ISSUED) {
            System.out.println("Materials not issued yet!");
            return;
        }
        System.out.print("Enter Produced Qty: ");
        int prod = sc.nextInt();
        System.out.print("Enter Scrap Qty: ");
        int scrap = sc.nextInt();
        ProductionReport pr = new ProductionReport(wo, prod, scrap);
        if (pr.applyTo(warehouse)) {
            System.out.println("Production reported: " + pr);
        }
    }

    private static void listWorkOrders() {
        System.out.println("\n--- Work Orders ---");
        for (WorkOrder w : workOrders) {
            System.out.println(w);
        }
    }

    private static WorkOrder findWorkOrder(int id) {
        for (WorkOrder w : workOrders) {
            if (w.getId() == id) return w;
        }
        System.out.println("Work Order not found!");
        return null;
    }
}
