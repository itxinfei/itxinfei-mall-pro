package com.itxinfei.mallpro.auth.feign;

import com.itxinfei.mallpro.ums.api.UmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/28 15:28
 */
@FeignClient("ums-server")
public interface MallUmsFeign extends UmsApi {
}
