package com.itxinfei.mallpro.ums.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.ums.entity.Member;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;

/**
 * 会员
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */
public interface MemberService extends IService<Member> {

    PageVo queryPage(QueryCondition params);

	Boolean checkData(String data, Integer type);

	void register(Member memberEntity, String code);

	Member queryUser(String username, String password);
}

