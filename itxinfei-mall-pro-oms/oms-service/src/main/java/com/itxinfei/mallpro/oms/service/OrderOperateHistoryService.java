package com.itxinfei.mallpro.oms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.oms.entity.OrderOperateHistory;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 订单操作历史记录
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
public interface OrderOperateHistoryService extends IService<OrderOperateHistory> {

    PageVo queryPage(QueryCondition params);
}

