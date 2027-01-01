package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.pms.entity.ProductAttrValue;
import com.itxinfei.mallpro.pms.vo.BaseGroupVO;

import java.util.List;

/**
 * spu属性值
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface ProductAttrValueService extends IService<ProductAttrValue> {

    PageVo queryPage(QueryCondition params);

	List<ProductAttrValue> querySearchAttrValueBySpuId(Long spuId);

	List<BaseGroupVO> queryAttrGroups(Long spuId, Long cateId);
}

