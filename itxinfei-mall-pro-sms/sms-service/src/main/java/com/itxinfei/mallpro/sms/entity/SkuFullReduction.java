package com.itxinfei.mallpro.sms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 商品满减信息
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 18:31:30
 */

@Data
@TableName("sms_sku_full_reduction")
public class SkuFullReduction implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * spu_id
	 */

	private Long skuId;
	/**
	 * 满多少
	 */

	private BigDecimal fullPrice;
	/**
	 * 减多少
	 */

	private BigDecimal reducePrice;
	/**
	 * 是否参与其他优惠
	 */

	private Integer addOther;

}
