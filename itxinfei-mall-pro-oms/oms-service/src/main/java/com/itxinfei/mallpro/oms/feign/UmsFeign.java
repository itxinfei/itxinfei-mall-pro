package com.itxinfei.mallpro.oms.feign;

import com.itxinfei.mallpro.ums.api.UmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author jiangli
 * @since 2020/1/31 14:46
 */
@FeignClient("ums-server")
public interface UmsFeign extends UmsApi {
}
