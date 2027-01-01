package com.itxinfei.mallpro.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 全国省市区信息
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 15:49:45
 */

@Data
@TableName("wms_sh_area")
public class ShArea implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * ID
	 */
	@TableId

	private Integer id;
	/**
	 * 父id
	 */

	private Integer pid;
	/**
	 * 简称
	 */

	private String shortname;
	/**
	 * 名称
	 */

	private String name;
	/**
	 * 全称
	 */

	private String mergerName;
	/**
	 * 层级 0 1 2 省市区县
	 */

	private Integer level;
	/**
	 * 拼音
	 */

	private String pinyin;
	/**
	 * 长途区号
	 */

	private String code;
	/**
	 * 邮编
	 */

	private String zipCode;
	/**
	 * 首字母
	 */

	private String first;
	/**
	 * 经度
	 */

	private String lng;
	/**
	 * 纬度
	 */

	private String lat;

}
