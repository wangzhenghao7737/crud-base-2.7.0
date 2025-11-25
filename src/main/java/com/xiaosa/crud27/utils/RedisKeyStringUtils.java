package com.xiaosa.crud27.utils;

public class RedisKeyStringUtils {
    public static String getKeyName(Long productId){
        return getKeyName(productId.toString());
    }
    public static String getKeyName(String productId){
        return "SecKill:productId:" + productId;
    }
    /**
     * 幂等
     */
    public static String IdempotentPermission(String productId,String userId){
        return "Ide:Perm:productId:" + productId + ":userId:" + userId;
    }
    public static String getProductKey(Long productId){
        return "product:" + productId;
    }
    public static String getBloomFilterKey(){
        return "crud:27:bloomfilter";
    }
    public static String getProductLockKey(Long productId){
        return "product:lock:" + productId;
    }
}
