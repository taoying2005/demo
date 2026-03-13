package com.example.demo.service;

import com.example.demo.entity.Supplier;
import java.util.List;
import java.util.Optional;

public interface SupplierService {
    Supplier save(Supplier supplier);
    Optional<Supplier> findById(Long id);
    List<Supplier> findAll();
    void deleteById(Long id);
    Supplier update(Supplier supplier);
    boolean login(String username, String password);
}