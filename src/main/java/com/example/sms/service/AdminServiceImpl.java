package com.example.sms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Admin;
import com.example.sms.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository repository;

    @Override
    public Admin findByEmail(String email) {
        return repository.findByEmail(email);
    }
    @Override
    public void register(Admin admin) {

        Admin existing = repository.findByEmail(admin.getEmail());

        if(existing == null){

            repository.save(admin);

        }

    }

    @Override
    public Admin login(String email, String password) {

        Admin admin = repository.findByEmail(email);

        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }

        return null;
    }

}