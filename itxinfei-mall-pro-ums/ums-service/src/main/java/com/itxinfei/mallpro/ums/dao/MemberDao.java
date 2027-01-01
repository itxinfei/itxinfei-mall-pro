package com.itxinfei.mallpro.ums.dao;

import com.itxinfei.mallpro.ums.entity.Member;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 会员
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
@Mapper
public interface MemberDao extends BaseMapper<Member> {

}
