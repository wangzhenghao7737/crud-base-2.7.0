package com.xiaosa.crud27.controller;

import com.xiaosa.model.SmsResult;
import com.xiaosa.service.SmsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/sms")
public class SmsController {
    @Resource
    private SmsService smsService;
    @GetMapping("/send")
    public String sendSms() {
        Map<String, Object> map = new HashMap<>();
        map.put("code", "1234");
        map.put("name", "小三");
        SmsResult result = smsService.sendSms("137", map);
        return result.isSuccess() ? "发送成功" : "发送失败";
    }
}
