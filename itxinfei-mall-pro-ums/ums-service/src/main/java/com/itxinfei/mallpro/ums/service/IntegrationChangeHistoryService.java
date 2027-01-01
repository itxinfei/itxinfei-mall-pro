package com.itxinfei.mallpro.ums.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.ums.entity.IntegrationChangeHistory;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 积分变化历史记录
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
public interface IntegrationChangeHistoryService extends IService<IntegrationChangeHistory> {

    PageVo queryPage(QueryCondition params);
}

