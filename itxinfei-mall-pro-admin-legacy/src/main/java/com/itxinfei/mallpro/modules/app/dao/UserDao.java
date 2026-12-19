/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.app.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxinfei.mallpro.modules.app.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户
 *
 * @author itxinfei
 */
@Mapper
public interface UserDao extends BaseMapper<UserEntity> {

}
