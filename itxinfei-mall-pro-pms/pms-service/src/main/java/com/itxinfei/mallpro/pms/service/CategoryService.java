package com.itxinfei.mallpro.pms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.pms.entity.Category;
import com.itxinfei.mallpro.pms.vo.CategoryVO;

import java.util.List;

/**
 * 商品三级分类
 *
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
public interface CategoryService extends IService<Category> {

    PageVo queryPage(QueryCondition params);

	List<CategoryVO> queryCategoryVO(Long pid);
}

