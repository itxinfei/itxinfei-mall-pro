package com.itxinfei.mallpro.pms.feign;

import com.itxinfei.mallpro.sms.api.MallSmsApi;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("sms-server")
public interface SkuSaleFeign extends MallSmsApi {

}