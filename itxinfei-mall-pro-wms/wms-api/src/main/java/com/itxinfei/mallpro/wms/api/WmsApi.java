package com.itxinfei.mallpro.wms.api;

import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.wms.vo.SkuLockVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/30 18:24
 */
public interface WmsApi {

	/**
	 * 下单并锁定库存
	 */
	@PostMapping("wms/waresku")
	Resp<Object> checkAndLockStore(@RequestBody List<SkuLockVO> skuLockVOS);
}
