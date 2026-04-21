package com.example.session12_ex2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PharmacyController {

    @GetMapping("/pharmacy")
    public String welcome() {
        return "Hệ thống quản lý kho thuốc - Đã cấu hình Lombok & Validation.";
    }
}