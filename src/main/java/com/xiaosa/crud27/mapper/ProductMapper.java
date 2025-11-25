package com.xiaosa.crud27.mapper;

import com.xiaosa.crud27.entiy.domain.Product;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author D14
* @description 针对表【product】的数据库操作Mapper
* @createDate 2025-11-24 17:54:42
* @Entity com.xiaosa.crud27.entiy.domain.Product
*/
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    List<Long> getIdList(@Param("start") Long start, @Param("limit") Long limit);
}




