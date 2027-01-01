package com.itxinfei.mallpro.ums.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.ums.entity.GrowthChangeHistory;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 成长值变化历史记录
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
public interface GrowthChangeHistoryService extends IService<GrowthChangeHistory> {

    PageVo queryPage(QueryCondition params);
}

