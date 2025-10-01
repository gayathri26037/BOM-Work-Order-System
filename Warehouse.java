package Manufacturing;

import java.util.*;

public class Warehouse {
    private String name;
    private Map<Product, Integer> stock;
    private Map<Product, Integer> reserved;

    public Warehouse(String name) {
        this.name = name;
        this.stock = new HashMap<>();
        this.reserved = new HashMap<>();
    }

    public void addStock(Product p, int qty) {
        stock.put(p, stock.getOrDefault(p, 0) + qty);
    }

    public boolean reserveMaterials(Map<Product, Integer> req) {
        for (Map.Entry<Product, Integer> e : req.entrySet()) {
            int available = stock.getOrDefault(e.getKey(), 0);
            if (available < e.getValue()) return false;
        }
        for (Map.Entry<Product, Integer> e : req.entrySet()) {
            reserved.put(e.getKey(), reserved.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        return true;
    }

    public boolean issueMaterials(Map<Product, Integer> req) {
        for (Map.Entry<Product, Integer> e : req.entrySet()) {
            int available = stock.getOrDefault(e.getKey(), 0);
            if (available < e.getValue()) return false;
        }
        for (Map.Entry<Product, Integer> e : req.entrySet()) {
            stock.put(e.getKey(), stock.get(e.getKey()) - e.getValue());
        }
        return true;
    }

    public void addFinished(Product p, int qty) {
        addStock(p, qty);
    }

    public void showStock() {
        System.out.println("\n--- Stock Summary (" + name + ") ---");
        for (Map.Entry<Product, Integer> e : stock.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}
