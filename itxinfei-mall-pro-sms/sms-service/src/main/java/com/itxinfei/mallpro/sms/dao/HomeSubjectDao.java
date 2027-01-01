package com.itxinfei.mallpro.sms.dao;

import com.itxinfei.mallpro.sms.entity.HomeSubject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 首页专题表【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-11 18:31:30
 */
@Mapper
public interface HomeSubjectDao extends BaseMapper<HomeSubject> {

}
