package com.example.customerservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class CustomerController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/profile")
    public String getCustomerProfile() {
        return "Dữ liệu trả về từ CustomerService đang chạy ở port: " + port;
    }
}