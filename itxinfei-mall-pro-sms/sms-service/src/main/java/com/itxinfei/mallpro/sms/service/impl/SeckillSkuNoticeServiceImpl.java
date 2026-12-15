package com.itxinfei.mallpro.sms.service.impl;

import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;

import com.itxinfei.mallpro.sms.dao.SeckillSkuNoticeDao;
import com.itxinfei.mallpro.sms.entity.SeckillSkuNotice;
import com.itxinfei.mallpro.sms.service.SeckillSkuNoticeService;

@Service("seckillSkuNoticeService")
public class SeckillSkuNoticeServiceImpl extends ServiceImpl<SeckillSkuNoticeDao, SeckillSkuNotice> implements SeckillSkuNoticeService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<SeckillSkuNotice> page = this.page(
                new Query<SeckillSkuNotice>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

}