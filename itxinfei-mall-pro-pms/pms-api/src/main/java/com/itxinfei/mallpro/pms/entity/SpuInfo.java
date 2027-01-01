package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * spu信息
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_spu_info")
public class SpuInfo implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 商品id
	 */
	@TableId

	private Long id;
	/**
	 * 商品名称
	 */

	private String spuName;
	/**
	 * 商品描述
	 */

	private String spuDescription;
	/**
	 * 所属分类id
	 */

	private Long catalogId;
	/**
	 * 品牌id
	 */

	private Long brandId;
	/**
	 * 上架状态[0 - 下架，1 - 上架]
	 */

	private Integer publishStatus;
	/**
	 *
	 */

	private Date createTime;
	/**
	 *
	 */

	private Date updateTime;

}
