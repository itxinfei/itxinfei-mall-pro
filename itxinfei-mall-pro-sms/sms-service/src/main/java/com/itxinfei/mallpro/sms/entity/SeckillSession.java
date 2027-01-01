package com.itxinfei.mallpro.sms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 秒杀活动场次
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 18:31:30
 */

@Data
@TableName("sms_seckill_session")
public class SeckillSession implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 场次名称
	 */

	private String name;
	/**
	 * 每日开始时间
	 */

	private Date startTime;
	/**
	 * 每日结束时间
	 */

	private Date endTime;
	/**
	 * 启用状态
	 */

	private Integer status;
	/**
	 * 创建时间
	 */

	private Date createTime;

}
