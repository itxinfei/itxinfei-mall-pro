package com.itxinfei.mallpro.pms.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.mallpro.pms.entity.Category;
import com.itxinfei.mallpro.pms.vo.CategoryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品三级分类
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */
@Mapper
public interface CategoryDao extends BaseMapper<Category> {

	List<CategoryVO> queryCategoryVO(Long pid);

}
