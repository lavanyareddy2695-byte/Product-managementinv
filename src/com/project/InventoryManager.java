package com.project;

// InventoryManager.java
import java.util.*;

public class InventoryManager {
    private Map<Integer, Product> productsMap = new HashMap<>();
    private ProductDAO dao = new ProductDAO();

    // Load all products from DB into memory
    public void loadFromDB() {
        List<Product> list = dao.getAllProducts();
        for (Product p : list) {
            productsMap.put(p.getId(), p);
        }
    }

    public Product addProduct(String name, int qty, double price) {
        int newId = dao.addProduct(name, qty, price);
        if (newId != -1) {
            Product p = new Product(newId, name, qty, price);
            productsMap.put(newId, p);
            return p;
        }
        return null;
    }

    public Product getProduct(int id) {
        return productsMap.get(id);
    }

    public Collection<Product> getAllProducts() {
        return productsMap.values();
    }

    public boolean updateProduct(int id, int newQty, double newPrice) {
        boolean ok = dao.updateProduct(id, newQty, newPrice);
        if (ok) {
            Product p = productsMap.get(id);
            if (p != null) {
                p.setQuantity(newQty);
                p.setPrice(newPrice);
            }
        }
        return ok;
    }

    public boolean deleteProduct(int id) {
        boolean ok = dao.deleteProduct(id);
        if (ok) {
            productsMap.remove(id);
        }
        return ok;
    }
}
