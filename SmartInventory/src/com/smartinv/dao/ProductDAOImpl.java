package com.smartinv.dao;

import com.smartinv.config.DBUtil;
import com.smartinv.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDAOImpl implements ProductDAO {
    @Override
    public Product create(Product p) throws Exception {
        String sql = "INSERT INTO products (sku, name, description, unit_price, quantity, min_quantity, supplier_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getSku());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setDouble(4, p.getUnitPrice());
            ps.setInt(5, p.getQuantity());
            ps.setInt(6, p.getMinQuantity());
            if (p.getSupplierId() == null) ps.setNull(7, Types.INTEGER); else ps.setInt(7, p.getSupplierId());
            ps.executeUpdate();
            
  
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
            return p;
        }
    }

    @Override
    public Optional<Product> findById(int id) throws Exception {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Product> findBySku(String sku) throws Exception {
        String sql = "SELECT * FROM products WHERE sku = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sku);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Product> findAll() throws Exception {
    	String sql = "SELECT * FROM products ORDER BY id";
        List<Product> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    @Override
    public Product update(Product p) throws Exception {

        String sql = "UPDATE products " +
                     "SET sku = ?, name = ?, description = ?, unit_price = ?, quantity = ?, min_quantity = ? " +
                     "WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getSku());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDescription());
            ps.setDouble(4, p.getUnitPrice());
            ps.setInt(5, p.getQuantity());
            ps.setInt(6, p.getMinQuantity());
            ps.setInt(7, p.getId());

            int rowsAffected = ps.executeUpdate();

            System.out.println("Rows updated = " + rowsAffected); // DEBUG LINE

            if (rowsAffected == 0) {
                throw new Exception("Update failed: no rows affected");
            }

            return p;
        }
    }



    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Product mapRow(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setSku(rs.getString("sku"));
        p.setName(rs.getString("name"));   
        p.setDescription(rs.getString("description"));
        p.setUnitPrice(rs.getDouble("unit_price"));
        p.setQuantity(rs.getInt("quantity"));
        p.setMinQuantity(rs.getInt("min_quantity"));
        return p;
    }

}
//my first git push
