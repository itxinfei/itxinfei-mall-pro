package com.itxinfei.mallpro.order.feign;

import com.itxinfei.mallpro.wms.api.WmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/31 11:28
 */
@FeignClient("wms-server")
public interface WmsFeign extends WmsApi {
}
