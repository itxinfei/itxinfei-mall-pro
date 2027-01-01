package com.itxinfei.mallpro.search.feign;

import com.itxinfei.mallpro.pms.api.MallPmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/13 22:49
 */
@FeignClient("pms-server")
public interface MallPmsFeign extends MallPmsApi{
}
