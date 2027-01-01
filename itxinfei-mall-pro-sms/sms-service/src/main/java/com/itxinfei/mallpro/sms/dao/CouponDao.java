package com.itxinfei.mallpro.sms.dao;

import com.itxinfei.mallpro.sms.entity.Coupon;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 优惠券信息
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
@Mapper
public interface CouponDao extends BaseMapper<Coupon> {

}
