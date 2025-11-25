package com.xiaosa.crud27.component;

import com.xiaosa.crud27.service.impl.BloomFilterWarmUpServiceImpl;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;

@Component
public class BloomFilterWarmup {
    @Resource
    private BloomFilterWarmUpServiceImpl bloomFilterWarmUpService;
    @EventListener(ApplicationReadyEvent.class)
    public void warmupBloomFilter(){
        bloomFilterWarmUpService.warmupBloomFilter();
    }
}
