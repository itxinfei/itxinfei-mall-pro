package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.SpuInfo;
import com.itxinfei.mallpro.pms.vo.SpuInfoVO;

/**
 * spu信息
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface SpuInfoService extends IService<SpuInfo> {

    PageVo<SpuInfo> queryPage(QueryCondition params);

	PageVo querySpuInfo(QueryCondition condition, Long catId);

	void saveSpuInfoVO(SpuInfoVO spuInfoVO);

	void updateSpuInfo(SpuInfo spuInfo);
}

