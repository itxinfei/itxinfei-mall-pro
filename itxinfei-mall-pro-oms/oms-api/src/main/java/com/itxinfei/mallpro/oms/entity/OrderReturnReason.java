package com.itxinfei.mallpro.oms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 退货原因
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-30 10:17:57
 */

@Data
@TableName("oms_order_return_reason")
public class OrderReturnReason implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 退货原因名
	 */

	private String name;
	/**
	 * 排序
	 */

	private Integer sort;
	/**
	 * 启用状态
	 */

	private Integer status;
	/**
	 * create_time
	 */

	private Date createTime;

}
