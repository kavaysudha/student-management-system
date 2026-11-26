package com.example.sms.service;

import com.example.sms.entity.Admin;

public interface AdminService {

    void register(Admin admin);

    Admin login(String email, String password);

    Admin findByEmail(String email);

}