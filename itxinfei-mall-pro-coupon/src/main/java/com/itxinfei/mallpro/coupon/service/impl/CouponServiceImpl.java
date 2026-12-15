package com.itxinfei.mallpro.coupon.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.common.utils.Query;

import com.itxinfei.mallpro.coupon.dao.CouponDao;
import com.itxinfei.mallpro.coupon.entity.CouponEntity;
import com.itxinfei.mallpro.coupon.service.CouponService;

@Service("couponService")
public class CouponServiceImpl extends ServiceImpl<CouponDao, CouponEntity> implements CouponService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<CouponEntity> page = this.page(
                new Query<CouponEntity>().getPage(params),
                new QueryWrapper<CouponEntity>()
        );

        return new PageUtils(page);
    }

}