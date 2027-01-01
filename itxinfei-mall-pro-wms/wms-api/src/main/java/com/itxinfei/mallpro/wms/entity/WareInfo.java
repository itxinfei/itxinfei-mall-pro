package com.itxinfei.mallpro.wms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 仓库信息
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 15:49:45
 */

@Data
@TableName("wms_ware_info")
public class WareInfo implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 仓库名
	 */

	private String name;
	/**
	 * 仓库地址
	 */

	private String address;
	/**
	 * 区域编码
	 */

	private String areacode;

}
