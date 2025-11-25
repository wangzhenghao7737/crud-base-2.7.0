package com.xiaosa.crud27.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.xiaosa.crud27.common.BaseCode;
import com.xiaosa.crud27.entiy.domain.Order;
import com.xiaosa.crud27.entiy.domain.Product;
import com.xiaosa.crud27.entiy.domain.User;
import com.xiaosa.crud27.exception.BusinessException;
import com.xiaosa.crud27.exception.SystemException;
import com.xiaosa.crud27.mapper.OrderMapper;
import com.xiaosa.crud27.mapper.ProductMapper;
import com.xiaosa.crud27.mapper.UserMapper;
import com.xiaosa.crud27.service.SecKillService;
import com.xiaosa.crud27.utils.RedisKeyStringUtils;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Service
public class SecKillServiceImpl implements SecKillService {

    @Resource
    private RedissonClient redissonClient;
    @Resource
    private DynamicTransactionalService dynamicTransactionalService;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private OrderMapper orderMapper;
    @Override
    public boolean doKill(Long userId, Long productId) {
        RLock lock = redissonClient.getLock(RedisKeyStringUtils.getKeyName(productId));
        try {
            lock.tryLock(1,-1, TimeUnit.SECONDS);
            return doSecKillTransactional(userId,productId);
        } catch (InterruptedException e) {
            throw new BusinessException(BaseCode.SECKILL_FAILED);
        }finally {
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
    }
    private boolean doSecKillTransactional(Long userId, Long productId){
       return  dynamicTransactionalService.executeInTransaction("master",status->{
           // 1 查看商品是否存在
           Product product = productMapper.selectById(productId);
           if(product == null){
               throw new BusinessException(BaseCode.PRODUCT_NOT_FOUND);
           }
           if(product.getStatus()==0){
               throw new BusinessException(BaseCode.PRODUCT_STOP_SALE);
           }
           if(product.getStock()<=0){
               throw new BusinessException(BaseCode.PRODUCT_SALE_OUT);
           }
           // 2 判断用户是否存在
           User user = userMapper.selectById(userId);
           if(user == null){
               throw new BusinessException(BaseCode.USER_NOT_EXIST);
           }
           // todo 其他判断，vip，折扣
           // 3 判断用户金额
           if(user.getMoney().compareTo(product.getPrice())<0){
               throw new BusinessException(BaseCode.USER_BALANCE_NOT_ENOUGH);
           }
           user.setMoney(user.getMoney().subtract(product.getPrice()));
           userMapper.updateById(user);
           // 4 减库存
           UpdateWrapper<Product> uw = new UpdateWrapper<>();
           uw.eq("id",productId);
           uw.set("stock",product.getStock()-1);
           if(product.getStock()==1){
               uw.set("status",0);
           }
           productMapper.update(null,uw);
           // 5 生成订单
           Order order = new Order();
           order.setStatus(1);
           order.setUserId(userId);
           order.setProductId(productId);
           order.setTotalPrice(product.getPrice());
           order.setQuantity(1);
           orderMapper.insert( order);
           return true;
       });
    }
}
