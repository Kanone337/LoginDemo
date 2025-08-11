package com.example.demo.services;

import com.example.demo.entitys.User;
import com.example.demo.repositorys.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public User registerUser(User user) {
        // 檢查帳號是否已存在
        if (userRepository.existsByAccount(user.getAccount())) {
            throw new RuntimeException("帳號已存在");
        }
        
        // 檢查信箱是否已存在
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("信箱已存在");
        }
        
        // 檢查電話是否已存在
        if (userRepository.existsByPhone(user.getPhone())) {
            throw new RuntimeException("電話已存在");
        }
        
        // 加密密碼
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    
    // 會員登入
    public Optional<User> loginUser(String account, String password) {
        Optional<User> user = userRepository.findByAccount(account);
        
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {
            return user;
        }
        
        return Optional.empty();
    }
    
    // 根據帳號查找使用者
    public Optional<User> findByAccount(String account) {
        return userRepository.findByAccount(account);
    }
    
}