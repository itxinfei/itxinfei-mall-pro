package com.itxinfei.mallpro.oms.dao;

import com.itxinfei.mallpro.oms.entity.OrderOperateHistory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单操作历史记录
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-30 10:17:57
 */
@Mapper
public interface OrderOperateHistoryDao extends BaseMapper<OrderOperateHistory> {

}
