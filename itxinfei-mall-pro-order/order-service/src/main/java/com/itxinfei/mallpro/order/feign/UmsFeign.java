package com.itxinfei.mallpro.order.feign;

import com.itxinfei.mallpro.ums.api.UmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/30 11:41
 */
@FeignClient("ums-server")
public interface UmsFeign extends UmsApi {
}
