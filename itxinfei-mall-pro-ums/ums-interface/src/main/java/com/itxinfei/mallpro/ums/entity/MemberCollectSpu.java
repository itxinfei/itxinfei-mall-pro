package com.itxinfei.mallpro.ums.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 会员收藏的商品
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-27 19:50:04
 */

@Data
@TableName("ums_member_collect_spu")
public class MemberCollectSpu implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * id
	 */
	@TableId

	private Long id;
	/**
	 * 会员id
	 */

	private Long memberId;
	/**
	 * spu_id
	 */

	private Long spuId;
	/**
	 * spu_name
	 */

	private String spuName;
	/**
	 * spu_img
	 */

	private String spuImg;
	/**
	 * create_time
	 */

	private Date createTime;

}
