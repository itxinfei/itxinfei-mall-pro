package com.itxinfei.mallpro.wms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.wms.entity.WareSku;
import com.itxinfei.mallpro.wms.vo.SkuLockVO;

import java.util.List;

/**
 * 商品库存
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 15:49:45
 */
public interface WareSkuService extends IService<WareSku> {

    PageVo queryPage(QueryCondition params);

	String checkAndLockStore(List<SkuLockVO> skuLockVOS);
}

