package com.itxinfei.mallpro.admin.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.admin.common.util.PageUtils;
import com.itxinfei.mallpro.admin.common.util.Query;
import com.itxinfei.mallpro.admin.dao.SysLogDao;
import com.itxinfei.mallpro.admin.entity.SysLogEntity;
import com.itxinfei.mallpro.admin.service.SysLogService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service("sysLogService")
public class SysLogServiceImpl extends ServiceImpl<SysLogDao, SysLogEntity> implements SysLogService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        String key = (String)params.get("key");

        IPage<SysLogEntity> page = this.page(
            new Query<SysLogEntity>().getPage(params),
            new QueryWrapper<SysLogEntity>().like(StrUtil.isNotBlank(key),"username", key)
        );

        return new PageUtils(page);
    }
}
