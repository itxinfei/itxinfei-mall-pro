/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.common.validator.group;

import jakarta.validation.GroupSequence;

/**
 * 定义校验顺序，如果AddGroup组失败，则UpdateGroup组不会再校验
 *
 * @author itxinfei
 */
@GroupSequence({AddGroup.class, UpdateGroup.class})
public interface Group {

}
