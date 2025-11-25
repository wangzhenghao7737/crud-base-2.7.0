package com.xiaosa.crud27.component;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Component
public class BusinessThreadPoolManager {

    private final ThreadPoolExecutor businessThreadPoolExecutor;

    public BusinessThreadPoolManager(@Qualifier("businessThreadPool") ThreadPoolExecutor businessThreadPoolExecutor) {
        this.businessThreadPoolExecutor = businessThreadPoolExecutor;
    }
    public void execute(Runnable runnable) {
        businessThreadPoolExecutor.execute(runnable);
    }
    public Future<?> submit(Runnable runnable) {
        return businessThreadPoolExecutor.submit(runnable);
    }
    // todo 参数限制
    public void setCorePoolSize(int corePoolSize) {
        businessThreadPoolExecutor.setCorePoolSize(corePoolSize);
    }
    // todo 参数限制
    public void setMaximumPoolSize(int maximumPoolSize) {
        businessThreadPoolExecutor.setMaximumPoolSize(maximumPoolSize);
    }
    // todo 参数限制
    public void setAliveTimeMillis(long keepAliveTime) {
        businessThreadPoolExecutor.setKeepAliveTime(keepAliveTime, TimeUnit.MILLISECONDS);
    }
    public void shutdown() {
        businessThreadPoolExecutor.shutdown();
    }
    public void shutdownNow() {
        if (!businessThreadPoolExecutor.isShutdown()){
            businessThreadPoolExecutor.shutdownNow();
        }
    }
}
