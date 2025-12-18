package com.smartinv.controller;

import com.smartinv.service.ProductService;
import com.smartinv.service.TransactionService;

public class MainController {
    private final ProductService productService;
    private final TransactionService transactionService;

    public MainController() throws Exception {
        this.productService = new ProductService();
        this.productService.loadCache();
        this.transactionService = new TransactionService(productService);
    }

    public ProductService getProductService() { return productService; }
    public TransactionService getTransactionService() { return transactionService; }
}
//my first git push
