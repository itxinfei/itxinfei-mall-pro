/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.sys.controller;

import com.itxinfei.mallpro.modules.app.interceptor.AuthorizationInterceptor;
import com.itxinfei.mallpro.modules.sys.entity.SysUserEntity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.ServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Controller公共组件
 * <p>
 * 原 SecurityUtils.getSubject().getPrincipal() 取 Shiro 会话主体；
 * 迁移后由 AuthorizationInterceptor 校验 JWT 后写入 request 属性。
 *
 * @author itxinfei
 */
public abstract class AbstractController {
    protected Logger logger = LoggerFactory.getLogger(getClass());

    protected SysUserEntity getUser() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        return (SysUserEntity) request.getAttribute(AuthorizationInterceptor.USER_ENTITY);
    }

    protected Long getUserId() {
        return getUser().getUserId();
    }
}
