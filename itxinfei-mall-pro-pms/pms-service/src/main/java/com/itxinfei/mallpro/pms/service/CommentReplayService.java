package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.CommentReplay;

/**
 * 商品评价回复关系
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface CommentReplayService extends IService<CommentReplay> {

    PageVo queryPage(QueryCondition params);
}

