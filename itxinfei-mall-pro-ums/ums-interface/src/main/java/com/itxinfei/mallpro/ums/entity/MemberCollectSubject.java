package com.itxinfei.mallpro.ums.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 会员收藏的专题活动
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-27 19:50:04
 */

@Data
@TableName("ums_member_collect_subject")
public class MemberCollectSubject implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * subject_id
	 */

	private Long subjectId;
	/**
	 * subject_name
	 */

	private String subjectName;
	/**
	 * subject_img
	 */

	private String subjectImg;
	/**
	 * 活动url
	 */

	private String subjectUrll;

}
