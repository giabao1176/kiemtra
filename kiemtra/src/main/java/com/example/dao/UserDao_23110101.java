package com.example.dao;

import com.example.model.User_23110101;
import javax.persistence.TypedQuery;

public class UserDao_23110101 extends AbstractDao_23110101<User_23110101> {
    public UserDao_23110101() {
        super(User_23110101.class);
    }

    public User_23110101 findByUsernameAndPassword(String username, String password) {
        try {
            TypedQuery<User_23110101> query = em.createQuery("SELECT u FROM User_23110101 u WHERE u.username = :username AND u.password = :password", User_23110101.class);
            query.setParameter("username", username);
            query.setParameter("password", password);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}