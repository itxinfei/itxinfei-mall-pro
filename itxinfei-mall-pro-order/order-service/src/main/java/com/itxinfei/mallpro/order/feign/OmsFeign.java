package com.itxinfei.mallpro.order.feign;

import com.itxinfei.mallpro.oms.api.OmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei
 * @since 2020/1/30 11:44
 */
@FeignClient("oms-server")
public interface OmsFeign extends OmsApi {
}
