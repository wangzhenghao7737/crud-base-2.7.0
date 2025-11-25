package com.xiaosa.crud27.service.impl;

import com.xiaosa.crud27.common.BaseCode;
import com.xiaosa.crud27.exception.SystemException;
import com.xiaosa.crud27.mapper.ProductMapper;
import com.xiaosa.crud27.utils.RedisKeyStringUtils;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBloomFilter;
import org.redisson.api.RedissonClient;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * springboot的启动操作
 * @PostConstruct
 * CommandLineRunner/ApplicationRunner
 * @EventListener + @Async
 */

@Slf4j
@Service
public class BloomFilterWarmUpServiceImpl {
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private ProductMapper productMapper;
    @Async("businessThreadPool")
    public void warmupBloomFilter() {
        log.info("bloomFilter init and warmup task start");
        RBloomFilter<Long> bloomFilter = redissonClient.getBloomFilter(RedisKeyStringUtils.getBloomFilterKey());
        if (bloomFilter.isExists()){
            return;
        }
        bloomFilter.tryInit(1000000,0.01);
        Long offset = 0L;
        Long batchSize = 1000L;
        while(true){
            try{
                List<Long> idList = productMapper.getIdList(offset, batchSize);
                if(idList.isEmpty()){
                    break;
                }
                bloomFilter.add(idList);
                Thread.sleep(50);
                offset = idList.get(idList.size() - 1)+1;
            }catch (Exception e){
                throw new SystemException(BaseCode.SYSTEM_BLOOMFILTER_WARMUP_ERROR,e);
            }
        }
        log.info("bloomFilter init and warmup finished {},{}"
        ,bloomFilter.count()
        ,bloomFilter.sizeInMemory());
    }
}
