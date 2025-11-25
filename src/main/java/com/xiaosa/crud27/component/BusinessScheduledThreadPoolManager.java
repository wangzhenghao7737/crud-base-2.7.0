package com.xiaosa.crud27.component;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Component
public class BusinessScheduledThreadPoolManager {
    private final ScheduledThreadPoolExecutor scheduledExecutor;

    public BusinessScheduledThreadPoolManager(@Qualifier("businessScheduledPool") ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.scheduledExecutor = scheduledThreadPoolExecutor;
    }
    public void execute(Runnable runnable) {
        scheduledExecutor.execute(runnable);
    }
    public void schedule(Runnable runnable, long delay) {
        scheduledExecutor.schedule(runnable, delay, TimeUnit.MILLISECONDS);
    }
    public void scheduleAtFixedRate(Runnable runnable, long initialDelay, long period) {
        scheduledExecutor.scheduleAtFixedRate(runnable, initialDelay, period, TimeUnit.MILLISECONDS);
    }
    public void scheduleWithFixedDelay(Runnable runnable, long initialDelay, long delay) {
        scheduledExecutor.scheduleWithFixedDelay(runnable, initialDelay, delay, TimeUnit.MILLISECONDS);
    }
}
