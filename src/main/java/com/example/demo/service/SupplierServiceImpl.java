package com.example.demo.service;

import com.example.demo.entity.Supplier;
import com.example.demo.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;

    @Autowired
    public SupplierServiceImpl(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @Override
    public Supplier save(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    @Override
    public Optional<Supplier> findById(Long id) {
        return supplierRepository.findById(id);
    }

    @Override
    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        supplierRepository.deleteById(id);
    }

    @Override
    public Supplier update(Supplier supplier) {
        return supplierRepository.update(supplier);
    }

    @Override
    public boolean login(String username, String password) {
        // 查找所有供应商
        List<Supplier> suppliers = supplierRepository.findAll();
        
        // 验证用户名和密码
        for (Supplier supplier : suppliers) {
            // 使用scode作为用户名，spassword作为密码进行验证
            if (supplier.getScode() != null && supplier.getScode().equals(username) && 
                supplier.getSpassword() != null && supplier.getSpassword().equals(password)) {
                return true;
            }
        }
        
        return false;
    }
}