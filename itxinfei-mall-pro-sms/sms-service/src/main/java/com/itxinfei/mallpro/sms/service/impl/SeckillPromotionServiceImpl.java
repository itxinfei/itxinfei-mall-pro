package com.itxinfei.mallpro.sms.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;

import com.itxinfei.mallpro.sms.dao.SeckillPromotionDao;
import com.itxinfei.mallpro.sms.entity.SeckillPromotion;
import com.itxinfei.mallpro.sms.service.SeckillPromotionService;

@Service("seckillPromotionService")
public class SeckillPromotionServiceImpl extends ServiceImpl<SeckillPromotionDao, SeckillPromotion> implements SeckillPromotionService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<SeckillPromotion> page = this.page(
                new Query<SeckillPromotion>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

}