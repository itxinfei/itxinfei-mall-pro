/**
 * Copyright (c) 2016-2019 人人开源 All rights reserved.
 *
 * https://www.renren.io
 *
 * 版权所有，侵权必究！
 */

package io.renren.modules.app.interceptor;

import io.jsonwebtoken.Claims;
import io.renren.common.exception.RRException;
import io.renren.modules.app.utils.JwtUtils;
import io.renren.modules.sys.entity.SysUserEntity;
import io.renren.modules.sys.service.SysUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;
import java.util.List;

/**
 * 权限(Token)验证
 * <p>
 * 替代原 ShiroFilterFactoryBean + OAuth2Filter 链：JWT 无状态校验，
 * 校验通过后把 userId 与 SysUserEntity 写入 request 属性供 Controller 取用。
 *
 * @author Mark sunlightcs@gmail.com
 */
@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private SysUserService sysUserService;

    public static final String USER_KEY = "userId";
    public static final String USER_ENTITY = "userEntity";

    /** 匿名白名单：登录、验证码、文档、健康检查等无需 token 的入口 */
    private static final List<String> ANONYMOUS_PATHS = Arrays.asList(
            "/sys/login", "/captcha.jpg", "/aaa.txt", "/swagger-ui.html",
            "/v3/api-docs", "/swagger-resources/**", "/webjars/**"
    );

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 静态资源与非 HandlerMethod 直接放行
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        String requestPath = request.getRequestURI();
        // 去掉 contextPath 前缀再匹配白名单
        String contextPath = request.getContextPath();
        if (StringUtils.isNotBlank(contextPath) && requestPath.startsWith(contextPath)) {
            requestPath = requestPath.substring(contextPath.length());
        }
        if (isAnonymous(requestPath)) {
            return true;
        }

        // 获取用户凭证
        String token = request.getHeader(jwtUtils.getHeader());
        if (StringUtils.isBlank(token)) {
            token = request.getParameter(jwtUtils.getHeader());
        }

        // 凭证为空
        if (StringUtils.isBlank(token)) {
            throw new RRException(jwtUtils.getHeader() + "不能为空", HttpStatus.UNAUTHORIZED.value());
        }

        Claims claims = jwtUtils.getClaimByToken(token);
        if (claims == null || jwtUtils.isTokenExpired(claims.getExpiration())) {
            throw new RRException(jwtUtils.getHeader() + "失效，请重新登录", HttpStatus.UNAUTHORIZED.value());
        }

        long userId = Long.parseLong(claims.getSubject());
        // 设置userId到request里
        request.setAttribute(USER_KEY, userId);
        // 加载用户实体供 getUser() 使用
        request.setAttribute(USER_ENTITY, sysUserService.getById(userId));

        return true;
    }

    private boolean isAnonymous(String requestPath) {
        for (String pattern : ANONYMOUS_PATHS) {
            if (pattern.endsWith("/**")) {
                String prefix = pattern.substring(0, pattern.length() - 3);
                if (requestPath.startsWith(prefix)) {
                    return true;
                }
            } else if (requestPath.equals(pattern)) {
                return true;
            }
        }
        return false;
    }
}
