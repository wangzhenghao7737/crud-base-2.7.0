package com.xiaosa.crud27.service.impl;

import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class DynamicTransactionalService {
    @Autowired
    private PlatformTransactionManager transactionManager;

    public void executeInTransaction(String dsName, TransactionCallbackWithoutResult action){
        executeInTransaction(dsName, Propagation.REQUIRED, Isolation.DEFAULT, action);
    }
    public void executeInTransaction(String dsName, Propagation propagation, TransactionCallbackWithoutResult action){
        executeInTransaction(dsName, propagation, Isolation.DEFAULT, action);
    }
    public void executeInTransaction(String dsName,
                                     Propagation propagation,
                                     Isolation isolation,
                                     TransactionCallbackWithoutResult action){
        executeInTransaction(dsName, propagation, isolation, status->{
            action.doInTransaction(status);
            return null;
        });
    }
    public <T> T executeInTransaction(String dsName, TransactionCallback<T> action){
        return executeInTransaction(dsName, Propagation.REQUIRED, Isolation.DEFAULT, action);
    }
    public <T> T executeInTransaction(String dsName,
                                      Propagation propagation,
                                      TransactionCallback<T> action){
        return executeInTransaction(dsName, propagation, Isolation.DEFAULT, action);
    }
    public <T> T executeInTransaction(String dsName,
                                      Propagation propagation,
                                      Isolation isolation,
                                      TransactionCallback<T> action){
        DefaultTransactionDefinition definition = new DefaultTransactionDefinition();
        definition.setPropagationBehavior(propagation.value());
        if (StringUtils.isBlank(dsName)) {
            throw new IllegalArgumentException("Data source name must not be blank");
        }
        if(isolation != Isolation.DEFAULT){
            definition.setIsolationLevel(isolation.value());
        }
        TransactionTemplate template = new TransactionTemplate(transactionManager, definition);
        DynamicDataSourceContextHolder.push(dsName);
        try {
            return template.execute(action);
        } finally {
            DynamicDataSourceContextHolder.clear();
        }
    }
}
