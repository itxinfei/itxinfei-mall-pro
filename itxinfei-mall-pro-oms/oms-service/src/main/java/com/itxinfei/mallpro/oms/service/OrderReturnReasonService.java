package com.itxinfei.mallpro.oms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.oms.entity.OrderReturnReason;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 退货原因
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
public interface OrderReturnReasonService extends IService<OrderReturnReason> {

    PageVo queryPage(QueryCondition params);
}

