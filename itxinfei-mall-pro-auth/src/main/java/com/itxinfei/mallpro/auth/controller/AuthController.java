package com.itxinfei.mallpro.auth.controller;

import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.core.utils.CookieUtils;
import com.itxinfei.mallpro.auth.config.JwtProperties;
import com.itxinfei.mallpro.auth.service.AuthService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/28 14:46
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	@Autowired
	private JwtProperties jwtProperties;

	@PostMapping("/accredit")
	public Resp<Object> accredit(@RequestParam("username") String username, @RequestParam("password") String password, HttpServletRequest request,
	                             HttpServletResponse response) {
		String token = authService.accredit(username, password);
		if (StringUtils.isBlank(token)) {
			return Resp.fail("登录失败，用户名或密码错误");
		}
		// 将token写入cookie,并指定httpOnly为true，防止通过JS获取和修改
		CookieUtils.setCookie(request, response, jwtProperties.getCookieName(), token, jwtProperties.getExpire() * 60);
		return Resp.ok("登录成功");
	}
}
