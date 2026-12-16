/**
 * Copyright (c) 2016-2019 人人开源 All rights reserved.
 *
 * https://www.renren.io
 *
 * 版权所有，侵权必究！
 */

package io.renren.modules.sys.controller;

import io.renren.modules.app.interceptor.AuthorizationInterceptor;
import io.renren.modules.sys.entity.SysUserEntity;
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
 * @author Mark sunlightcs@gmail.com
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
