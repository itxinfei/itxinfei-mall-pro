package com.itxinfei.mallpro.pms.feign;

import com.itxinfei.mallpro.sms.api.GmallSmsApi;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("sms-server")
public interface SkuSaleFeign extends GmallSmsApi {

}