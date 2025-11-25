package com.xiaosa.crud27.service;

import com.xiaosa.crud27.entiy.domain.Product;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author D14
* @description 针对表【product】的数据库操作Service
* @createDate 2025-11-24 17:54:42
*/
public interface ProductService extends IService<Product> {
    Product getProductById(Long productId);
}
