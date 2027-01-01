package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.io.Serializable;

import lombok.Data;

/**
 * sku信息
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_sku_info")
public class SkuInfo implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * skuId
	 */
	@TableId

	private Long skuId;
	/**
	 * spuId
	 */

	private Long spuId;
	/**
	 *
	 */

	private String skuCode;
	/**
	 * sku名称
	 */

	private String skuName;
	/**
	 * sku介绍描述
	 */

	private String skuDesc;
	/**
	 * 所属分类id
	 */

	private Long catalogId;
	/**
	 * 品牌id
	 */

	private Long brandId;
	/**
	 * 默认图片
	 */

	private String skuDefaultImg;
	/**
	 * 标题
	 */

	private String skuTitle;
	/**
	 * 副标题
	 */

	private String skuSubtitle;
	/**
	 * 价格
	 */

	private BigDecimal price;
	/**
	 * 重量
	 */

	private BigDecimal weight;

}
