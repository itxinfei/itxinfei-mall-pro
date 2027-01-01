package com.itxinfei.mallpro.pms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import lombok.Data;

/**
 * 商品评价回复关系
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@Data
@TableName("pms_comment_replay")
public class CommentReplay implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 评论id
	 */

	private Long commentId;
	/**
	 * 回复id
	 */

	private Long replyId;

}
