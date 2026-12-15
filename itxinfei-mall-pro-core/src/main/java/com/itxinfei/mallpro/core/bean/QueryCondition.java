package com.itxinfei.mallpro.core.bean;

import lombok.Data;

@Data
public class QueryCondition {

    private Long page;

    private Long limit;

    private String sidx;

    private String order;

    private String asc = "asc";

    private String key;
}
