/**
 * Copyright (c) 2026 itxinfei All rights reserved.
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.datasource.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

/**
 * 多数据源
 *
 * @author itxinfei
 */
public class DynamicDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        return DynamicContextHolder.peek();
    }

}
