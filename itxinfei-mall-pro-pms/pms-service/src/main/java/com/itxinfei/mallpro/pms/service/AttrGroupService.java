package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.AttrGroup;
import com.itxinfei.mallpro.pms.vo.GroupVO;

import java.util.List;

/**
 * 属性分组
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface AttrGroupService extends IService<AttrGroup> {

    PageVo queryPage(QueryCondition params);

	PageVo queryGroupByPage(QueryCondition queryCondition, Long catId);

	GroupVO queryGroupByGid(Long gid);

	List<GroupVO> queryByCid(Long cid);
}

