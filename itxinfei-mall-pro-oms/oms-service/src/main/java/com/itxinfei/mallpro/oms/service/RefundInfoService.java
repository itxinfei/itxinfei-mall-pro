package com.itxinfei.mallpro.oms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.oms.entity.RefundInfo;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 退款信息
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
public interface RefundInfoService extends IService<RefundInfo> {

    PageVo queryPage(QueryCondition params);
}

