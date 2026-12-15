package com.itxinfei.mallpro.pms.service.impl;

import com.itxinfei.mallpro.pms.dao.CategoryDao;
import com.itxinfei.mallpro.pms.entity.Category;
import com.itxinfei.mallpro.pms.service.CategoryService;
import com.itxinfei.mallpro.pms.vo.CategoryVO;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;

import java.util.List;

@Service("categoryService")
public class CategoryServiceImpl extends ServiceImpl<CategoryDao, Category> implements CategoryService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<Category> page = this.page(
                new Query<Category>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

	@Override
	public List<CategoryVO> queryCategoryVO(Long pid) {
		return this.baseMapper.queryCategoryVO(pid);
	}

}