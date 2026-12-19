/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.sys.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.mallpro.common.utils.R;
import com.itxinfei.mallpro.modules.sys.entity.SysUserTokenEntity;

/**
 * 用户Token
 *
 * @author itxinfei
 */
public interface SysUserTokenService extends IService<SysUserTokenEntity> {

	/**
	 * 生成token
	 * @param userId  用户ID
	 */
	R createToken(long userId);

	/**
	 * 退出，修改token值
	 * @param userId  用户ID
	 */
	void logout(long userId);

}
