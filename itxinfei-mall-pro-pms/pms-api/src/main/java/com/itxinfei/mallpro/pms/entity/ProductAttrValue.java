package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * spu属性值
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_product_attr_value")
public class ProductAttrValue implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 商品id
	 */

	private Long spuId;
	/**
	 * 属性id
	 */

	private Long attrId;
	/**
	 * 属性名
	 */

	private String attrName;
	/**
	 * 属性值
	 */

	private String attrValue;
	/**
	 * 顺序
	 */

	private Integer attrSort;
	/**
	 * 快速展示【是否展示在介绍上；0-否 1-是】
	 */

	private Integer quickShow;

}
