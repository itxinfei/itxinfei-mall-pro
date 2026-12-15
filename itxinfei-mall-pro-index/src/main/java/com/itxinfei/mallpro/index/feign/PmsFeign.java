package com.itxinfei.mallpro.index.feign;

import com.itxinfei.mallpro.pms.api.GmallPmsApi;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author jiangli
 * @since 2020/1/17 22:20
 */
@FeignClient("pms-server")
public interface PmsFeign extends GmallPmsApi{
}
