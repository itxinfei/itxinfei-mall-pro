package com.itxinfei.mallpro.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 商品库存
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 15:49:45
 */

@Data
@TableName("wms_ware_sku")
public class WareSku implements Serializable {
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
	 * 仓库id
	 */

	private Long wareId;
	/**
	 * 库存数
	 */

	private Integer stock;
	/**
	 * sku_name
	 */

	private String skuName;
	/**
	 * 锁定库存
	 */

	private Integer stockLocked;

}
