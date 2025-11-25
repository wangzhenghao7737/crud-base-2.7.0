package com.xiaosa.crud27.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaosa.crud27.entiy.domain.Order;
import com.xiaosa.crud27.service.OrderService;
import com.xiaosa.crud27.mapper.OrderMapper;
import org.springframework.stereotype.Service;

/**
* @author D14
* @description 针对表【order】的数据库操作Service实现
* @createDate 2025-11-19 16:46:35
*/
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order>
    implements OrderService{

}




