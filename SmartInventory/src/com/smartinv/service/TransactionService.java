package com.smartinv.service;

import com.smartinv.dao.ProductDAO;
import com.smartinv.dao.ProductDAOImpl;
import com.smartinv.dao.TransactionDAO;
import com.smartinv.dao.TransactionDAOImpl;
import com.smartinv.model.InventoryTransaction;
import com.smartinv.model.Product;

import java.util.List;
import java.util.Optional;

public class TransactionService {
    private final TransactionDAO txnDao = (TransactionDAO) new TransactionDAOImpl();
    private final ProductDAO productDao = (ProductDAO) new ProductDAOImpl();
    private final ProductService productService;

    public TransactionService(ProductService productService) {
        this.productService = productService;
    }

   
    public synchronized InventoryTransaction stockIn(int productId, int amount, String note) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        Optional<Product> pOpt = productService.findById(productId);
        if (!pOpt.isPresent()) throw new Exception("Product not found");
        Product p = pOpt.get();
        int newQty = p.getQuantity() + amount;
        p.setQuantity(newQty);
        productDao.update(p);
        productService.findById(productId).ifPresent(pp -> pp.setQuantity(newQty));
        InventoryTransaction txn = new InventoryTransaction(productId, amount, "IN", note);
        InventoryTransaction created = txnDao.create(txn);
        return created;
    }

    public synchronized InventoryTransaction stockOut(int productId, int amount, String note) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        Optional<Product> pOpt = productService.findById(productId);
        if (!pOpt.isPresent()) throw new Exception("Product not found");
        Product p = pOpt.get();
        if (p.getQuantity() < amount) throw new Exception("Insufficient stock");
        int newQty = p.getQuantity() - amount;
        p.setQuantity(newQty);
        productDao.update(p);
        productService.findById(productId).ifPresent(pp -> pp.setQuantity(newQty));
        InventoryTransaction txn = new InventoryTransaction(productId, -amount, "OUT", note);
        InventoryTransaction created = txnDao.create(txn);

       
        if (newQty < p.getMinQuantity()) {
            System.out.println("⚠ LOW STOCK ALERT: '" + p.getName() + "' current qty: " + newQty + " (min: " + p.getMinQuantity() + ")");
        }
        return created;
    }

    public List<InventoryTransaction> getTransactionsForProduct(int productId) throws Exception {
        return txnDao.findByProductId(productId);
    }

    public List<InventoryTransaction> getAllTransactions() throws Exception {
        return txnDao.findAll();
    }
}
//my first git push
