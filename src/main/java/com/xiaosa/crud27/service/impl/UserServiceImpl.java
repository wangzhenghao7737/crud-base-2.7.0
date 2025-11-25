package com.xiaosa.crud27.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaosa.crud27.entiy.domain.User;
import com.xiaosa.crud27.entiy.dto.UserPage;
import com.xiaosa.crud27.service.UserService;
import com.xiaosa.crud27.mapper.UserMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author D14
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-11-19 16:46:35
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Resource
    private UserMapper userMapper;

    @Override
    @DS("master")
//    @DataSource(DataSourceConstant.MASTER)
    public User masterGetById(Long id) {
        return userMapper.selectById( id);
    }
    @Override
    @DS("slave_1")
    public User slaveGetById(Long id) {
        return userMapper.selectById(id);
    }
    @Override
    @DS("slave_1")
    public List<User> getUserPage(UserPage userPage){
        Page page = new Page(userPage.getPageNum(),userPage.getPageSize());
        QueryWrapper< User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sex","男");
        queryWrapper.le("age",18);
        userMapper.selectPage(page, queryWrapper);
        return page.getRecords();
    }

    @Override
    public int updateUserRole(int start, int end) {
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        updateWrapper.between("id",start,end);
        updateWrapper.set("role",1);
        return userMapper.update(null,updateWrapper);
    }
}




