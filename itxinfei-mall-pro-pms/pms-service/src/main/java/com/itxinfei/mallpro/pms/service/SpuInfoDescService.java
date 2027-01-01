package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.SpuInfoDesc;

/**
 * spu信息介绍
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface SpuInfoDescService extends IService<SpuInfoDesc> {

    PageVo queryPage(QueryCondition params);
}

