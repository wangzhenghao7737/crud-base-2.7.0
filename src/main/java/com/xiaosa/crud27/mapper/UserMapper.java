package com.xiaosa.crud27.mapper;

import com.xiaosa.crud27.entiy.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author D14
* @description 针对表【user】的数据库操作Mapper
* @createDate 2025-11-19 16:46:35
* @Entity generator.domain.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




