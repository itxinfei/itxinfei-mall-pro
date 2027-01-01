package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * sku销售属性&值
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_sku_sale_attr_value")
public class SkuSaleAttrValue implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * sku_id
	 */

	private Long skuId;
	/**
	 * attr_id
	 */

	private Long attrId;
	/**
	 * 销售属性名
	 */

	private String attrName;
	/**
	 * 销售属性值
	 */

	private String attrValue;
	/**
	 * 顺序
	 */

	private Integer attrSort;

}
