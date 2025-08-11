package com.example.demo.repositorys;

import com.example.demo.entitys.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // 根據帳號查找使用者資料
    Optional<User> findByAccount(String account);
    
    // 檢查帳號是否已存在
    boolean existsByAccount(String account);
    
    // 檢查電話是否已存在
    boolean existsByPhone(String phone);
    
    // 檢查信箱是否已存在
    boolean existsByEmail(String email);
    
}