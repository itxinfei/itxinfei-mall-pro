package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * 属性分组
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_attr_group")
public class AttrGroup implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 分组id
	 */
	@TableId

	private Long attrGroupId;
	/**
	 * 组名
	 */

	private String attrGroupName;
	/**
	 * 排序
	 */

	private Integer sort;
	/**
	 * 描述
	 */

	private String descript;
	/**
	 * 组图标
	 */

	private String icon;
	/**
	 * 所属分类id
	 */

	private Long catelogId;

}
