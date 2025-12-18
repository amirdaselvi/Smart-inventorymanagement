package com.smartinv.service;

import com.smartinv.dao.ProductDAO;
import com.smartinv.dao.ProductDAOImpl;
import com.smartinv.model.Product;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProductService {
    private final ProductDAO dao = new ProductDAOImpl();
    private final Map<Integer, Product> cache = new ConcurrentHashMap<>();

    public void loadCache() throws Exception {
        List<Product> all = dao.findAll();
        cache.clear();
        for (Product p: all) cache.put(p.getId(), p);
    }

    public List<Product> listAll() {
        List<Product> out = new ArrayList<>(cache.values());
        out.sort(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
        return out;
    }

    public synchronized Product addProduct(Product p) throws Exception {
        Optional<Product> ex = dao.findBySku(p.getSku());
        if (ex.isPresent()) throw new Exception("SKU already exists");
        Product created = dao.create(p);
        cache.put(created.getId(), created);
        return created;
    }

    public synchronized Product updateProduct(Product p) throws Exception {
        dao.update(p);     
        loadCache();       
        return p;
    }


    public synchronized boolean deleteProduct(int id) throws Exception {
        boolean ok = dao.delete(id);
        if (ok) cache.remove(id);
        return ok;
    }

    public Optional<Product> findById(int id) {
        return Optional.ofNullable(cache.get(id));
    }

    public Optional<Product> findBySku(String sku) {
        return cache.values().stream().filter(p -> p.getSku().equalsIgnoreCase(sku)).findFirst();
    }

    public List<Product> search(String term) {
        String q = term == null ? "" : term.trim().toLowerCase();
        List<Product> res = new ArrayList<>();
        for (Product p : cache.values()) {
            if (p.getName().toLowerCase().contains(q) || p.getSku().toLowerCase().contains(q)) res.add(p);
        }
        res.sort(Comparator.comparing(Product::getName));
        return res;
    }

   
    public List<Product> getLowStockProducts() {
        List<Product> low = new ArrayList<>();
        for (Product p: cache.values()) {
            if (p.getQuantity() < p.getMinQuantity()) low.add(p);
        }
        low.sort(Comparator.comparing(Product::getName));
        return low;
    }

    
    public double getTotalInventoryValue() {
        double total = 0;
        for (Product p: cache.values()) {
            total += p.getUnitPrice() * p.getQuantity();
        }
        return total;
    }
}
//my first git push
