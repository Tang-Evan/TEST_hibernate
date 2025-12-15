package com.example.Dao;

import com.example.bean.User;

public interface UserDao {
    User getUserByAccount(String uaccount);
    Boolean RegisterUser(User user);
    Integer updateUserPassword(User user);
}
