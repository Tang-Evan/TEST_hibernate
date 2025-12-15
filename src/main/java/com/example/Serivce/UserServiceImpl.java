package com.example.Serivce;

import com.example.Dao.UserDao;
import com.example.bean.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
//用戶注冊、登入和密碼重置
public class UserServiceImpl implements UserSerivce {
    @Autowired
    private UserDao userDao;

    @Override
    public User getUserByAccount(String uaccount){
        return userDao.getUserByAccount(uaccount);
    }

    @Override
    public Boolean RegisterUser(User user) {
        boolean RR = userDao.RegisterUser(user);
        if (RR) {
            System.out.println("新增用戶資料成功");
            return true;
        }else{
            System.out.println("新增用戶資料失敗");
            return false;
        }
    }

    @Override
    public Integer updateUserPassword(User user) {
        Integer UR = userDao.updateUserPassword(user);
        if (UR == 1 ) {
            System.out.println("更新用戶資料成功");
            System.out.println(UR);
            return UR;
        }else{
            System.out.println("更新用戶資料失敗");
            return UR;
        }
    }
}
