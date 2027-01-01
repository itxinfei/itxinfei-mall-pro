package com.itxinfei.mallpro.ums.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.ums.entity.MemberLoginLog;
import com.itxinfei.mallpro.ums.service.MemberLoginLogService;

/**
 * 会员登录记录
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */

@RestController
@RequestMapping("ums/memberloginlog")
public class MemberLoginLogController {
    @Autowired
    private MemberLoginLogService memberLoginLogService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('ums:memberloginlog:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = memberLoginLogService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('ums:memberloginlog:info')")
    public Resp<MemberLoginLog> info(@PathVariable("id") Long id){
		MemberLoginLog memberLoginLog = memberLoginLogService.getById(id);

        return Resp.ok(memberLoginLog);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('ums:memberloginlog:save')")
    public Resp<Object> save(@RequestBody MemberLoginLog memberLoginLog){
		memberLoginLogService.save(memberLoginLog);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('ums:memberloginlog:update')")
    public Resp<Object> update(@RequestBody MemberLoginLog memberLoginLog){
		memberLoginLogService.updateById(memberLoginLog);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('ums:memberloginlog:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		memberLoginLogService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
