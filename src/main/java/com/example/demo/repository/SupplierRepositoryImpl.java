package com.example.demo.repository;

import com.example.demo.entity.Supplier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SupplierRepositoryImpl implements SupplierRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public SupplierRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Supplier save(Supplier supplier) {
        String sql = "INSERT INTO supplier (name, contact_person, phone, email, address, scode, spassword, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP) " +
                     "RETURNING id";
        
        Long id = jdbcTemplate.queryForObject(sql, Long.class,
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress(),
                supplier.getScode(),
                supplier.getSpassword());
        
        supplier.setId(id);
        return supplier;
    }

    @Override
    public Optional<Supplier> findById(Long id) {
        String sql = "SELECT * FROM supplier WHERE id = ?";
        try {
            Supplier supplier = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Supplier.class), id);
            return Optional.of(supplier);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Supplier> findAll() {
        String sql = "SELECT * FROM supplier";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Supplier.class));
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM supplier WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public Supplier update(Supplier supplier) {
        String sql = "UPDATE supplier SET name = ?, contact_person = ?, phone = ?, email = ?, address = ?, scode = ?, spassword = ?, updated_at = CURRENT_TIMESTAMP " +
                     "WHERE id = ?";
        
        jdbcTemplate.update(sql,
                supplier.getName(),
                supplier.getContactPerson(),
                supplier.getPhone(),
                supplier.getEmail(),
                supplier.getAddress(),
                supplier.getScode(),
                supplier.getSpassword(),
                supplier.getId());
        
        return supplier;
    }
}