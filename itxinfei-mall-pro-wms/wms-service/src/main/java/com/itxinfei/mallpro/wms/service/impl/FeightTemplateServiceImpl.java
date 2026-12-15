package com.itxinfei.mallpro.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.wms.dao.FeightTemplateDao;
import com.itxinfei.mallpro.wms.entity.FeightTemplate;
import com.itxinfei.mallpro.wms.service.FeightTemplateService;
import org.springframework.stereotype.Service;

@Service("feightTemplateService")
public class FeightTemplateServiceImpl extends ServiceImpl<FeightTemplateDao, FeightTemplate> implements FeightTemplateService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<FeightTemplate> page = this.page(
                new Query<FeightTemplate>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

}