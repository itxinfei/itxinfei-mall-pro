package com.itxinfei.mallpro.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.wms.dao.ShAreaDao;
import com.itxinfei.mallpro.wms.entity.ShArea;
import com.itxinfei.mallpro.wms.service.ShAreaService;
import org.springframework.stereotype.Service;

@Service("shAreaService")
public class ShAreaServiceImpl extends ServiceImpl<ShAreaDao, ShArea> implements ShAreaService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<ShArea> page = this.page(
                new Query<ShArea>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

}