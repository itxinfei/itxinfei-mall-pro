package com.itxinfei.mallpro.auth.service;

import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.core.utils.JwtUtils;
import com.itxinfei.mallpro.auth.config.JwtProperties;
import com.itxinfei.mallpro.auth.feign.MallUmsFeign;
import com.itxinfei.mallpro.ums.entity.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/28 15:06
 */
@Service
public class AuthService 
{
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AuthService.class);
	private MallUmsFeign gmallUmsFeign;
	@Autowired
	private JwtProperties jwtProperties;

	public String accredit(String username, String password) {
		// 调用微服务，执行查询
		Resp<Member> resp = this.gmallUmsFeign.queryUser(username, password);
		Member memberEntity = resp.getData();

		// 如果查询结果为null，则直接返回null
		if (memberEntity == null) {
			return null;
		}

		// 生成token
		Map<String, Object> map = new HashMap<>();
		map.put("id", memberEntity.getId());
		map.put("username", memberEntity.getUsername());
		try {
			return JwtUtils.generateToken(map, jwtProperties.getPrivateKey(), jwtProperties.getExpire());
		} catch (Exception e) {
			log.error("accredit", e);
		}

		return null;
	}
}
