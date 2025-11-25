package com.xiaosa.crud27.controller;

import com.xiaosa.crud27.annotation.RequestLogging;
import com.xiaosa.crud27.common.BaseResponse;
import com.xiaosa.crud27.entiy.domain.User;
import com.xiaosa.crud27.entiy.dto.UserPage;
import com.xiaosa.crud27.service.UserService;
import com.xiaosa.crud27.utils.RandomUserGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;
    @Resource
    @Qualifier("businessScheduledPool")
    private ScheduledThreadPoolExecutor businessScheduledPool;

    @Resource(name = "businessThreadPool")
    private ThreadPoolExecutor businessThreadPool;

    private ScheduledFuture<?> scheduledFuture;
    //todo  线程池
    //todo  分布式锁与多数据源redis
    //todo 编程式事务
    @RequestLogging
    @GetMapping("/{id}")
    public BaseResponse<User> getById(@PathVariable("id") Long id) {
        return BaseResponse.success(userService.masterGetById(id));
    }
    @GetMapping("/slave/{id}")
    public BaseResponse<User> getByIdSlave(@PathVariable("id") Long id) {
        return BaseResponse.success(userService.slaveGetById(id));
    }
    @GetMapping("/page")
    public BaseResponse<List<User>> page(@RequestBody UserPage userPage){
        List<User> userPage1 = userService.getUserPage(userPage);
        return BaseResponse.success(userPage1);
    }

    @PutMapping("/add/{num}")
    public BaseResponse<Boolean> addUser(@PathVariable("num") int num) {
        if(scheduledFuture != null && !scheduledFuture.isCancelled()){
            scheduledFuture.cancel(true);
        }
//        List<User> users = RandomUserGenerator.generateUsers(num);
//        boolean b = userService.saveBatch(users);
        AtomicInteger i = new AtomicInteger();
        scheduledFuture = businessScheduledPool.scheduleWithFixedDelay(() -> {
            List<User> users = RandomUserGenerator.generateUsers(num);
            userService.saveBatch(users);
            log.info("insert batch {}", i.incrementAndGet());
        }, 5, 1, TimeUnit.SECONDS);
        return BaseResponse.success();
    }
    @GetMapping("/cancel")
    public BaseResponse<Boolean> cancelAddUser() {
        if(scheduledFuture != null && !scheduledFuture.isCancelled()){
            boolean cancel = scheduledFuture.cancel(true);
            return BaseResponse.success(cancel);
        }
        return BaseResponse.success(false);
    }
    @PostMapping("/update")
    public BaseResponse<Boolean> updateUser(@RequestParam("num") int num,@RequestParam("batch") int batch) {
        businessThreadPool.execute(() -> {
            int current = 0;
            while (current*batch <= num) {

                int start = current * batch;
                int end = Math.min(num-(current*batch), batch);
                userService.updateUserRole(start, start+end);
                log.info("update {} - {}", current,current*batch);
                current++;
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        return BaseResponse.success();
    }
}
