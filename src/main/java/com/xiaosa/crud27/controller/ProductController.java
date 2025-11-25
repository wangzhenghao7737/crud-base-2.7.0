package com.xiaosa.crud27.controller;

import com.xiaosa.crud27.common.BaseResponse;
import com.xiaosa.crud27.entiy.domain.Product;
import com.xiaosa.crud27.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/product")
public class ProductController {
    @Resource
    private ProductService productService;

    @GetMapping("/{id}")
    public BaseResponse<Product> getProductById(@PathVariable("id") Long id) {
        return BaseResponse.success(productService.getProductById(id));
    }
}
