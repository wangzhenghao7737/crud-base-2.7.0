package com.xiaosa.crud27.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaosa.crud27.common.BaseCode;
import com.xiaosa.crud27.entiy.domain.Product;
import com.xiaosa.crud27.exception.BusinessException;
import com.xiaosa.crud27.mapper.ProductMapper;
import com.xiaosa.crud27.service.ProductService;
import com.xiaosa.crud27.utils.RedisKeyStringUtils;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.Duration;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
        implements ProductService {
    @Resource
    private ProductMapper productMapper;
    @Resource
    private RedisTemplate<String,Object> redisTemplate;
    @Resource
    private RedissonClient redissonClient;

    @Override
    @DS("master")
    public Product getProductById(Long productId) {
        // key 为redis中，单独商品的key
        String key = RedisKeyStringUtils.getProductKey(productId);
        RBloomFilter<Long> bloomFilter = redissonClient.getBloomFilter(RedisKeyStringUtils.getBloomFilterKey());
        // 商品是否存在,存储的key是商品id,避免缓存穿透
        if(!bloomFilter.contains(productId)){
            throw new BusinessException(BaseCode.PRODUCT_NOT_EXIST);
        }
        Product product = (Product) redisTemplate.opsForValue().get(key);
        if(product != null){
            log.info("Get product from redis");
            return product;
        }
        // 布隆过滤器未命中
        String productLockKey = RedisKeyStringUtils.getProductLockKey(productId);
        RLock lock = redissonClient.getLock(productLockKey);
        try{
            if(lock.tryLock(1,  TimeUnit.SECONDS)){
                // 双重检查，避免多个线程重查询
                product = (Product) redisTemplate.opsForValue().get(key);
                if (product != null){
                    log.info("Get product from redis, double checked!");
                    return product;
                }
                product = productMapper.selectById(productId);
                if(product == null){
                    throw new BusinessException(BaseCode.PRODUCT_NOT_EXIST);
                }
                redisTemplate.opsForValue().set(key,product, Duration.ofMinutes(
                        30 + new Random().nextInt(10)
                ));
                bloomFilter.add(productId);
                log.info("Get product from db");
                return product;
            }else {
                throw new BusinessException(BaseCode.SYSTEM_BUSY);
            }
        }catch (InterruptedException e){
            throw new BusinessException(BaseCode.SYSTEM_BUSY);
        }finally {
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
    }
}
