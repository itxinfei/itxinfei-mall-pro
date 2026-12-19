package com.itxinfei.mallpro.pms.vo;

import com.itxinfei.mallpro.pms.entity.Attr;
import com.itxinfei.mallpro.pms.entity.AttrAttrgroupRelation;
import com.itxinfei.mallpro.pms.entity.AttrGroup;
import lombok.Data;

import java.util.List;

/**
 * @author itxinfei
 * @since 2020/1/11 13:27
 */
@Data
public class GroupVO extends AttrGroup {

	private List<Attr> attrEntities;

	private List<AttrAttrgroupRelation> relations;
}
