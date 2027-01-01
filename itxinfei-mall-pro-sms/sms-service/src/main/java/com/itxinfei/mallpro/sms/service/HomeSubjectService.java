package com.itxinfei.mallpro.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.sms.entity.HomeSubject;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 首页专题表【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
public interface HomeSubjectService extends IService<HomeSubject> {

    PageVo queryPage(QueryCondition params);
}

