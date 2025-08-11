package com.example.demo.controllers;

import com.example.demo.entitys.User;
import com.example.demo.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            // 驗證輸入
            if (user.getAccount() == null || user.getAccount().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "帳號不能為空");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "密碼不能為空");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "信箱不能為空");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (user.getPhone() == null || user.getPhone().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "電話不能為空");
                return ResponseEntity.badRequest().body(response);
            }
            
            User savedUser = userService.registerUser(user);
            response.put("success", true);
            response.put("message", "註冊成功");
            response.put("user", savedUser.getAccount());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> loginData) {
        Map<String, Object> response = new HashMap<>();
        String account = loginData.get("account");
        String password = loginData.get("password");
        
        if (account == null || account.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "帳號不能為空");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (password == null || password.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "密碼不能為空");
            return ResponseEntity.badRequest().body(response);
        }
        
        Optional<User> user = userService.loginUser(account, password);
        
        if (user.isPresent()) {
            response.put("success", true);
            response.put("message", "登入成功");
            response.put("user", user.get().getAccount());
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "帳號或密碼錯誤");
            return ResponseEntity.badRequest().body(response);
        }
    }

}