package com.itxinfei.mallpro.order.feign;

import com.itxinfei.mallpro.sms.api.MallSmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/26 15:01
 */
@FeignClient("sms-server")
public interface SmsFeign extends MallSmsApi {
}
