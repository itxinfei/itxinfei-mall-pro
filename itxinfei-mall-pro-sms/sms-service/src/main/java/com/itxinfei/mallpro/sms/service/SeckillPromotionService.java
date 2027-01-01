package com.itxinfei.mallpro.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.sms.entity.SeckillPromotion;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 秒杀活动
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
public interface SeckillPromotionService extends IService<SeckillPromotion> {

    PageVo queryPage(QueryCondition params);
}

