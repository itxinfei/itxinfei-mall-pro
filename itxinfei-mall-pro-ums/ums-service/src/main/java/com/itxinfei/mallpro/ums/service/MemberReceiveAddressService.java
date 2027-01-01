package com.itxinfei.mallpro.ums.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.ums.entity.MemberReceiveAddress;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 会员收货地址
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
public interface MemberReceiveAddressService extends IService<MemberReceiveAddress> {

    PageVo queryPage(QueryCondition params);
}

