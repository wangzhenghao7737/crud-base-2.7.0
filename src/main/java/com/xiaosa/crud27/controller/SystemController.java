package com.xiaosa.crud27.controller;

import com.xiaosa.crud27.common.BaseResponse;
import com.xiaosa.crud27.utils.RedisKeyStringUtils;
import org.redisson.api.RedissonClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/system")
public class SystemController {
    @Resource
    private RedissonClient redissonClient;

    @DeleteMapping
    public BaseResponse<Boolean> deleteAllBloomFilter(){
        boolean delete = redissonClient.getBloomFilter(RedisKeyStringUtils.getBloomFilterKey()).delete();
        return BaseResponse.success(delete);
    }
}
