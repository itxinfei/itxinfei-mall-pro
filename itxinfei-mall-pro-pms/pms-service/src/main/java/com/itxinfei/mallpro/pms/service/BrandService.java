package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.Brand;

/**
 * 品牌
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface BrandService extends IService<Brand> {

    PageVo queryPage(QueryCondition params);
}

