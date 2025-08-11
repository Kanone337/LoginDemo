package com.example.demo.entitys;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "帳號不能為空")
    @Column(unique = true)
    private String account;
    
    @NotBlank(message = "密碼不能為空")
    @Size(min = 6, message = "密碼至少需要6位")
    private String password;
    
    @NotBlank(message = "電話不能為空")
    @Pattern(regexp = "^09\\d{8}$", message = "電話格式不正確")
    private String phone;
    
    @NotBlank(message = "信箱不能為空")
    @Email(message = "信箱格式不正確")
    private String email;
    
    // 建構函數
    public User() {
    }
    
    public User(String account, String password, String phone, String email) {
        this.account = account;
        this.password = password;
        this.phone = phone;
        this.email = email;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getAccount() {
        return account;
    }
    
    public void setAccount(String account) {
        this.account = account;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}