package com.itxinfei.mallpro.admin.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.admin.common.util.PageUtils;
import com.itxinfei.mallpro.admin.entity.SysLogEntity;

import java.util.Map;

/**
 * 系统日志
 */
public interface SysLogService extends IService<SysLogEntity> {

    PageUtils queryPage(Map<String, Object> params);

}
