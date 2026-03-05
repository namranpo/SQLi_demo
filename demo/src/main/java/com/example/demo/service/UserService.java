package com.example.demo.service;

import com.example.demo.log_handle.User;
import com.example.demo.repo.RepoHandle;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @PersistenceContext
    private EntityManager entityManager;

    public boolean login(String username, String password){

        String sql = "SELECT * FROM users WHERE username = '"
                + username + "' AND password = '" + password + "'";

        Query query = entityManager.createNativeQuery(sql, User.class);

        List<User> result = query.getResultList();

        return !result.isEmpty();
    }
}
