package com.example.Dao;

import com.example.bean.User;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.io.Serializable;

@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public User getUserByAccount(String uaccount) {
        try {
            Session session = sessionFactory.getCurrentSession();
            Query query = session.createQuery("FROM User WHERE uaccount = :uaccount");
            query.setParameter("uaccount", uaccount);

            return (User) query.uniqueResult();
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Boolean RegisterUser(User user) {
        try{
            Session session = sessionFactory.getCurrentSession();
            Serializable serializable = session.save(user);
            System.out.println(serializable);
            return true;//返回操作成功
        }catch (Exception e){
            e.printStackTrace();
            return false;//返回操作失敗
        }
    }

    @Override
    public Integer updateUserPassword(User user) {
        try{
            Session session = sessionFactory.getCurrentSession();
            session.update(user);
            return 1;
        }catch(Exception e){
            e.printStackTrace();
            return -1;
        }
    }
}
