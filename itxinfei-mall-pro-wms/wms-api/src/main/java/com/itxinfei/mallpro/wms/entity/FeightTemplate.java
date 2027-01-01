package com.itxinfei.mallpro.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 运费模板
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 15:49:45
 */

@Data
@TableName("wms_feight_template")
public class FeightTemplate implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * name
	 */

	private String name;
	/**
	 * 计费类型【0->按重量，1->按件数】
	 */

	private Integer chargeType;
	/**
	 * 首重
	 */

	private BigDecimal firstWeight;
	/**
	 * 首费
	 */

	private BigDecimal firstFee;
	/**
	 * 续重
	 */

	private BigDecimal continueWeight;
	/**
	 * 续费
	 */

	private BigDecimal continueFee;
	/**
	 * 目的地
	 */

	private Long dest;

}
