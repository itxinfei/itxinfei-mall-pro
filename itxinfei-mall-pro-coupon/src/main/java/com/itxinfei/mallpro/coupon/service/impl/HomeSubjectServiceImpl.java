package com.itxinfei.mallpro.coupon.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.common.utils.PageUtils;
import com.itxinfei.mallpro.common.utils.Query;

import com.itxinfei.mallpro.coupon.dao.HomeSubjectDao;
import com.itxinfei.mallpro.coupon.entity.HomeSubjectEntity;
import com.itxinfei.mallpro.coupon.service.HomeSubjectService;

@Service("homeSubjectService")
public class HomeSubjectServiceImpl extends ServiceImpl<HomeSubjectDao, HomeSubjectEntity> implements HomeSubjectService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<HomeSubjectEntity> page = this.page(
                new Query<HomeSubjectEntity>().getPage(params),
                new QueryWrapper<HomeSubjectEntity>()
        );

        return new PageUtils(page);
    }

}