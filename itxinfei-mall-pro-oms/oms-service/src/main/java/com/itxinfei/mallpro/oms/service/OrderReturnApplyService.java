package com.itxinfei.mallpro.oms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.oms.entity.OrderReturnApply;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 订单退货申请
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
public interface OrderReturnApplyService extends IService<OrderReturnApply> {

    PageVo queryPage(QueryCondition params);
}

