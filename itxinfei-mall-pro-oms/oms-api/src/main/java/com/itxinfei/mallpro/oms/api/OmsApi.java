package com.itxinfei.mallpro.oms.api;

import com.itxinfei.mallpro.oms.entity.Order;
import com.itxinfei.mallpro.oms.vo.OrderSubmitVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author itxinfei
 * @since 2020/1/30 11:44
 */
public interface OmsApi {

	@PostMapping("oms/order")
	Order saveOrder(@RequestBody OrderSubmitVO orderSubmitVO);
}
