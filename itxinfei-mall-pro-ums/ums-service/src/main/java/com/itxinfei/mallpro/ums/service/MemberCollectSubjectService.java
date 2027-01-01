package com.itxinfei.mallpro.ums.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.ums.entity.MemberCollectSubject;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 会员收藏的专题活动
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
public interface MemberCollectSubjectService extends IService<MemberCollectSubject> {

    PageVo queryPage(QueryCondition params);
}

