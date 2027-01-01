package com.itxinfei.mallpro.index.feign;

import com.itxinfei.mallpro.pms.api.MallPmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/17 22:20
 */
@FeignClient("pms-server")
public interface PmsFeign extends MallPmsApi{
}
