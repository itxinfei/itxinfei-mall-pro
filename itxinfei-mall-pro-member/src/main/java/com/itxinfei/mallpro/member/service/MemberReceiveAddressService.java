package com.itxinfei.mallpro.member.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.member.entity.MemberReceiveAddressEntity;

import java.util.Map;

/**
 * 会员收货地址
 *
 * @author itxinfei（心飞为你飞）
 * @email leifengyang@gmail.com
 * @date 2019-10-08 09:47:05
 */
public interface MemberReceiveAddressService extends IService<MemberReceiveAddressEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

