package com.smartinv.dao;

import com.smartinv.config.DBUtil;
import com.smartinv.model.InventoryTransaction;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {
    @Override
    public InventoryTransaction create(InventoryTransaction txn) throws Exception {
        String sql = "INSERT INTO inventory_transactions (product_id, change_amount, type, note) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, txn.getProductId());
            ps.setInt(2, txn.getChangeAmount());
            ps.setString(3, txn.getType());
            ps.setString(4, txn.getNote());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) txn.setId(rs.getInt(1));
            }
            return txn;
        }
    }

    @Override
    public List<InventoryTransaction> findByProductId(int productId) throws Exception {
        String sql = "SELECT * FROM inventory_transactions WHERE product_id=? ORDER BY created_at DESC";
        List<InventoryTransaction> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public List<InventoryTransaction> findAll() throws Exception {
        String sql = "SELECT * FROM inventory_transactions ORDER BY created_at DESC";
        List<InventoryTransaction> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private InventoryTransaction mapRow(ResultSet rs) throws SQLException {
        InventoryTransaction t = new InventoryTransaction();
        t.setId(rs.getInt("id"));
        t.setProductId(rs.getInt("product_id"));
        t.setChangeAmount(rs.getInt("change_amount"));
        t.setType(rs.getString("type"));
        t.setNote(rs.getString("note"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) t.setCreatedAt(ts.toLocalDateTime());
        return t;
    }
}
