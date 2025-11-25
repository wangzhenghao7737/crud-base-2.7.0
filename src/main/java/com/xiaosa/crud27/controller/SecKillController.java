package com.xiaosa.crud27.controller;

import com.xiaosa.crud27.common.BaseResponse;
import com.xiaosa.crud27.service.SecKillService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/seckill")
public class SecKillController {
    @Resource
    private SecKillService secKillService;

    @PutMapping("/doKill")
    public BaseResponse<Boolean> doKill(@RequestParam("userId") Long userId,@RequestParam("productId") Long productId) {
        return BaseResponse.success(secKillService.doKill(userId, productId));
    }
}
