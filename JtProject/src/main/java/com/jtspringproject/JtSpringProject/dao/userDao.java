package com.jtspringproject.JtSpringProject.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.jtspringproject.JtSpringProject.models.User;

@Repository
public class userDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public List<User> getAllUser() {
        Session session = this.sessionFactory.getCurrentSession();
        return session.createQuery("from User", User.class).list();   // ✅ FIXED
    }

    @Transactional
    public User saveUser(User user) {
        sessionFactory.getCurrentSession().saveOrUpdate(user);
        return user;
    }

    @Transactional
    public User getUser(String username, String password) {
        Query<User> query = sessionFactory.getCurrentSession()
                .createQuery("from User where username = :username", User.class); // ✅ FIXED

        query.setParameter("username", username);

        try {
            User user = query.getSingleResult();
            if (password.equals(user.getPassword())) {
                return user;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    @Transactional
    public boolean userExists(String username) {
        Query<User> query = sessionFactory.getCurrentSession()
                .createQuery("from User where username = :username", User.class); // ✅ FIXED

        query.setParameter("username", username);
        return !query.getResultList().isEmpty();
    }

    @Transactional
    public User getUserByUsername(String username) {
        Query<User> query = sessionFactory.getCurrentSession()
                .createQuery("from User where username = :username", User.class); // ✅ FIXED

        query.setParameter("username", username);

        try {
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}

