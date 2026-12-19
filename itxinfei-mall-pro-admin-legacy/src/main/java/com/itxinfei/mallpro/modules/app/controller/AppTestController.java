/**
 * Copyright (c) 2026 itxinfei
 *

 *
 * 版权所有，侵权必究！
 */

package com.itxinfei.mallpro.modules.app.controller;

import com.itxinfei.mallpro.common.utils.R;
import com.itxinfei.mallpro.modules.app.annotation.Login;
import com.itxinfei.mallpro.modules.app.annotation.LoginUser;
import com.itxinfei.mallpro.modules.app.entity.UserEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * APP测试接口
 *
 * @author itxinfei
 */
@RestController
@RequestMapping("/app")

public class AppTestController {

    @Login
    @GetMapping("userInfo")

    public R userInfo(@LoginUser UserEntity user){
        return R.ok().put("user", user);
    }

    @Login
    @GetMapping("userId")

    public R userInfo(@RequestAttribute("userId") Integer userId){
        return R.ok().put("userId", userId);
    }

    @GetMapping("notToken")

    public R notToken(){
        return R.ok().put("msg", "无需token也能访问。。。");
    }

}
