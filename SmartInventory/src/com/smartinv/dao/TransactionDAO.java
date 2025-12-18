package com.smartinv.dao;

import com.smartinv.model.InventoryTransaction;
import java.util.List;

public interface TransactionDAO {
    InventoryTransaction create(InventoryTransaction txn) throws Exception;
    List<InventoryTransaction> findByProductId(int productId) throws Exception;
    List<InventoryTransaction> findAll() throws Exception;
}
//my first git push

