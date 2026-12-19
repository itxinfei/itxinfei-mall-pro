/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.app.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.modules.app.entity.UserEntity;
import com.itxinfei.mallpro.modules.app.form.LoginForm;

/**
 * 用户
 *
 * @author itxinfei
 */
public interface UserService extends IService<UserEntity> {

	UserEntity queryByMobile(String mobile);

	/**
	 * 用户登录
	 * @param form    登录表单
	 * @return        返回用户ID
	 */
	long login(LoginForm form);
}
