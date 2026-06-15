package com.ecommerce.customerservice.controller;

import com.ecommerce.customerservice.dto.CustomerRequestDTO;
import com.ecommerce.customerservice.dto.CustomerResponseDTO;
import com.ecommerce.customerservice.dto.LoginRequestDTO;
import com.ecommerce.customerservice.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // POST /api/v1/customers/register - Đăng ký khách hàng
    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO> register(@RequestBody CustomerRequestDTO request) {
        CustomerResponseDTO response = customerService.register(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET /api/v1/customers/{id} - Lấy thông tin khách hàng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(@PathVariable Long id) {
        CustomerResponseDTO response = customerService.getCustomerById(id);
        return ResponseEntity.ok(response);
    }

    // PUT /api/v1/customers/login - Đăng nhập
    @PutMapping("/login")
    public ResponseEntity<CustomerResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        CustomerResponseDTO response = customerService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}