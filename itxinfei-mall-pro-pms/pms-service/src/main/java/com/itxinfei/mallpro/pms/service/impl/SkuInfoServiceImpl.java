package com.itxinfei.mallpro.pms.service.impl;

import com.itxinfei.mallpro.pms.dao.SkuInfoDao;
import com.itxinfei.mallpro.pms.entity.SkuInfo;
import com.itxinfei.mallpro.pms.service.SkuInfoService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;

@Service("skuInfoService")
public class SkuInfoServiceImpl extends ServiceImpl<SkuInfoDao, SkuInfo> implements SkuInfoService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<SkuInfo> page = this.page(
                new Query<SkuInfo>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

}