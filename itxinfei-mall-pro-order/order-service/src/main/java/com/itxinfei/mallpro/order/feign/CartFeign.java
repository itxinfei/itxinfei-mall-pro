package com.itxinfei.mallpro.order.feign;

import com.itxinfei.mallpro.cart.api.CartApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/30 11:43
 */
@FeignClient("cart-server")
public interface CartFeign extends CartApi {
}
