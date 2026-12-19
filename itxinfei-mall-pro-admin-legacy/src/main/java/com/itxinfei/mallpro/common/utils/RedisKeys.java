/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.common.utils;

/**
 * Redis所有Keys
 *
 * @author itxinfei
 */
public class RedisKeys {

    public static String getSysConfigKey(String key){
        return "sys:config:" + key;
    }
}
