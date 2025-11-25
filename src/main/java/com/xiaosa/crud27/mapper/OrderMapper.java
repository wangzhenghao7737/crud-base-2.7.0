package com.xiaosa.crud27.mapper;

import com.xiaosa.crud27.entiy.domain.Order;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author D14
* @description 针对表【order】的数据库操作Mapper
* @createDate 2025-11-19 16:46:35
* @Entity generator.domain.Order
*/
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

}




