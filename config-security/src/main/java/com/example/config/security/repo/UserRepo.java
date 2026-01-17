package com.example.config.security.repo;

import com.example.config.security.entity.Product;
import com.example.config.security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}
