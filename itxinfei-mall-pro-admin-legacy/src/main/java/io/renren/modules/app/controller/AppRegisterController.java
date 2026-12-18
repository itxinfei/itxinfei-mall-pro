/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.app.controller;

import com.itxinfei.mallpro.common.utils.R;
import com.itxinfei.mallpro.common.validator.ValidatorUtils;
import com.itxinfei.mallpro.modules.app.entity.UserEntity;
import com.itxinfei.mallpro.modules.app.form.RegisterForm;
import com.itxinfei.mallpro.modules.app.service.UserService;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * 注册
 *
 * @author itxinfei
 */
@RestController
@RequestMapping("/app")

public class AppRegisterController {
    @Autowired
    private UserService userService;

    @PostMapping("register")

    public R register(@RequestBody RegisterForm form){
        //表单校验
        ValidatorUtils.validateEntity(form);

        UserEntity user = new UserEntity();
        user.setMobile(form.getMobile());
        user.setUsername(form.getMobile());
        user.setPassword(DigestUtils.sha256Hex(form.getPassword()));
        user.setCreateTime(new Date());
        userService.save(user);

        return R.ok();
    }
}
