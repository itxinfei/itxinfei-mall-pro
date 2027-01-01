package com.itxinfei.mallpro.wms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.wms.entity.WareOrderTaskDetail;

/**
 * 库存工作单
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 15:49:45
 */
public interface WareOrderTaskDetailService extends IService<WareOrderTaskDetail> {

    PageVo queryPage(QueryCondition params);
}

