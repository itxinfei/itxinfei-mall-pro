package com.itxinfei.mallpro.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.sms.entity.Coupon;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 优惠券信息
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
public interface CouponService extends IService<Coupon> {

    PageVo queryPage(QueryCondition params);
}

