package com.itxinfei.mallpro.sms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 专题商品
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-11 18:31:30
 */

@Data
@TableName("sms_home_subject_spu")
public class HomeSubjectSpu implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 专题名字
	 */

	private String name;
	/**
	 * 专题id
	 */

	private Long subjectId;
	/**
	 * spu_id
	 */

	private Long spuId;
	/**
	 * 排序
	 */

	private Integer sort;

}
