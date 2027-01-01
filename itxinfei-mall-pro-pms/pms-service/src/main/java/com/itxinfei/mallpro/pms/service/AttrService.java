package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.Attr;
import com.itxinfei.mallpro.pms.vo.AttrVO;

/**
 * 商品属性
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface AttrService extends IService<Attr> {

    PageVo queryPage(QueryCondition params);

	PageVo queryAttrByCidAndType(QueryCondition queryCondition, Long cid, Integer type);

	void saveAttrVO(AttrVO attrVO);
}

