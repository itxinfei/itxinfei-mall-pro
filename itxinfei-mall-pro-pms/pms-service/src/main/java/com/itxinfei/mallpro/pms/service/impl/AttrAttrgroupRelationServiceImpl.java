package com.itxinfei.mallpro.pms.service.impl;

import com.itxinfei.mallpro.pms.dao.AttrAttrgroupRelationDao;
import com.itxinfei.mallpro.pms.entity.AttrAttrgroupRelation;
import com.itxinfei.mallpro.pms.service.AttrAttrgroupRelationService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.Query;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service("attrAttrgroupRelationService")
public class AttrAttrgroupRelationServiceImpl extends ServiceImpl<AttrAttrgroupRelationDao, AttrAttrgroupRelation> implements AttrAttrgroupRelationService {

    @Override
    public PageVo queryPage(QueryCondition params) {
        IPage<AttrAttrgroupRelation> page = this.page(
                new Query<AttrAttrgroupRelation>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageVo(page);
    }

	@Override
	@Transactional
	public void deleteByAttrGroupIdAndAttrGroupId(List<AttrAttrgroupRelation> relations) {
		relations.forEach(relationEntity -> {
			this.remove(new QueryWrapper<AttrAttrgroupRelation>()
					.eq("attr_id", relationEntity.getAttrId())
					.eq("attr_group_id", relationEntity.getAttrGroupId())
			);
		});
	}

}