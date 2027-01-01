package com.itxinfei.mallpro.oms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.oms.entity.Order;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.oms.vo.OrderSubmitVO;

/**
 * 订单
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
public interface OrderService extends IService<Order> {

    PageVo queryPage(QueryCondition params);

	Order saveOrder(OrderSubmitVO orderSubmitVO);
}

