package com.itxinfei.mallpro.pay.listener;

import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.itxinfei.mallpro.pay.config.AlipayTemplate;
import com.itxinfei.mallpro.pay.vo.PayVo;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/2/1 13:19
 */
@Component
public class PayConsumer 
{
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(PayConsumer.class);
	private AlipayTemplate alipayTemplate;

	/**
	 * 支付
	 */
	@RabbitListener(bindings = @QueueBinding(
			value = @Queue(value = "gmall.order.pay.queue", durable = "true"),
			exchange = @Exchange(
					value = "GMALL-ORDER-EXCHANGE",
					ignoreDeclarationExceptions = "true",
					type = ExchangeTypes.TOPIC),
			key = {"order.pay"}
	))
	public void pay(PayVo payVo) {
		try {
			String form = alipayTemplate.pay(payVo);
		} catch (AlipayApiException e) {
			log.error("pay", e);
		}

	}
}
