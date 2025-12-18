package com.smartinv.dao;

import com.smartinv.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductDAO {
    Product create(Product p) throws Exception;
    Optional<Product> findById(int id) throws Exception;
    Optional<Product> findBySku(String sku) throws Exception;
    List<Product> findAll() throws Exception;
    Product update(Product p) throws Exception;
    boolean delete(int id) throws Exception;
}
//my first git push
