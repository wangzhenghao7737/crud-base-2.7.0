package com.xiaosa.crud27.scheduledTask;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class Task {
    // todo 每天3点缓存热点商品
    @Scheduled(zone = "Asia/Shanghai",cron = "0 0 3 * * ?")
    public void PrepareHotProduct() {
        System.out.println("PrepareHotProduct");
    }
}
