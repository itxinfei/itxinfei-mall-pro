/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.app.form;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;

/**
 * 登录表单
 *
 * @author itxinfei
 */
@Data

public class LoginForm {

    @NotBlank(message="手机号不能为空")
    private String mobile;

    @NotBlank(message="密码不能为空")
    private String password;

}
