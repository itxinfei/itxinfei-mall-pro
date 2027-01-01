package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * spu图片
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_spu_images")
public class SpuImages implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * spu_id
	 */

	private Long spuId;
	/**
	 * 图片名
	 */

	private String imgName;
	/**
	 * 图片地址
	 */

	private String imgUrl;
	/**
	 * 顺序
	 */

	private Integer imgSort;
	/**
	 * 是否默认图
	 */

	private Integer defaultImg;

}
