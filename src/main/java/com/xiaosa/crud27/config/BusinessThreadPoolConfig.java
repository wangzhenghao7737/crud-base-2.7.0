package com.xiaosa.crud27.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class BusinessThreadPoolConfig {
    @Bean("businessThreadPool")
    public ThreadPoolExecutor createBusinessThreadPool() {
        return new ThreadPoolExecutor(
                3,5,10, TimeUnit.SECONDS,
                new LinkedBlockingDeque<>(),
                new ThreadFactory() {
                    final AtomicInteger count =new AtomicInteger(0);
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r,"business-thread-pool-"+count.getAndIncrement());
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy());
    }
    @Bean("businessScheduledPool")
    public ScheduledThreadPoolExecutor createScheduledThreadPoolExecutor(){
        return new ScheduledThreadPoolExecutor(2,
                new ThreadFactory() {
                    final AtomicInteger count =new AtomicInteger(0);
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r,"scheduled-thread-pool-"+count.getAndIncrement());
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy());
    }
}
