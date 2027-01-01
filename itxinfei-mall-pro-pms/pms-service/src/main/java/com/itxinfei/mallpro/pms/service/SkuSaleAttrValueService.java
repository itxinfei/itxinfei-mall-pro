package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.SkuSaleAttrValue;

import java.util.List;

/**
 * sku销售属性&值
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */
public interface SkuSaleAttrValueService extends IService<SkuSaleAttrValue> {

	PageVo queryPage(QueryCondition params);

	List<SkuSaleAttrValue> querySkuSaleAttrValueBySkuId(Long spuId);
}

