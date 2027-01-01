package com.itxinfei.mallpro.wms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.wms.entity.ShArea;

/**
 * 全国省市区信息
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 15:49:45
 */
public interface ShAreaService extends IService<ShArea> {

    PageVo queryPage(QueryCondition params);
}

