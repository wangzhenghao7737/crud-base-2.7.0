package com.xiaosa.crud27.service;

import com.xiaosa.crud27.entiy.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xiaosa.crud27.entiy.dto.UserPage;

import java.util.List;


/**
* @author D14
* @description 针对表【user】的数据库操作Service
* @createDate 2025-11-19 16:46:35
*/
public interface UserService extends IService<User> {
    User masterGetById(Long id);
    User slaveGetById(Long id);
    List<User> getUserPage(UserPage userPage);
    int updateUserRole(int start,int end);
}
