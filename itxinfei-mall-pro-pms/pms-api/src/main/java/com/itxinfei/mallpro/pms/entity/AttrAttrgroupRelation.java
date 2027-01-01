package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * 属性&属性分组关联
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_attr_attrgroup_relation")
public class AttrAttrgroupRelation implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 属性id
	 */

	private Long attrId;
	/**
	 * 属性分组id
	 */

	private Long attrGroupId;
	/**
	 * 属性组内排序
	 */

	private Integer attrSort;

}
