package com.itxinfei.mallpro.wms.vo;

import lombok.Data;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/30 17:05
 */
@Data
public class SkuLockVO {

	private Long skuId;

	private Integer count;

	private Boolean locked; // 库存足够就锁定

	private Long wareId; // 锁定的仓库id

	private String orderToken;
}
