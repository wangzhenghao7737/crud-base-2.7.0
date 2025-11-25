package com.xiaosa.crud27.annotation;

import com.xiaosa.crud27.common.DataSourceConstant;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface DataSource {
    String value() default DataSourceConstant.MASTER;
}
