package com.example.demo.repo;

import com.example.demo.log_handle.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoHandle extends JpaRepository<User, Integer> {
   User findByUsername(String username);
}
