package com.itxinfei.mallpro.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.sms.dto.SkuSaleDTO;
import com.itxinfei.mallpro.sms.entity.SkuBounds;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.sms.vo.SaleVO;

import java.util.List;

/**
 * 商品sku积分设置
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
public interface SkuBoundsService extends IService<SkuBounds> {

    PageVo queryPage(QueryCondition params);

	void saveSkuSaleInfo(SkuSaleDTO skuSaleDTO);

	List<SaleVO> querySaleBySkuId(Long skuId);
}

