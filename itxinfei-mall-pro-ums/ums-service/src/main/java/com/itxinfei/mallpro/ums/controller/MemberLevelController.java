package com.itxinfei.mallpro.ums.controller;

import java.util.Arrays;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.itxinfei.mallpro.ums.entity.MemberLevel;
import com.itxinfei.mallpro.ums.service.MemberLevelService;

/**
 * 会员等级
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-27 19:50:04
 */

@RestController
@RequestMapping("ums/memberlevel")
public class MemberLevelController {
    @Autowired
    private MemberLevelService memberLevelService;

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('ums:memberlevel:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = memberLevelService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('ums:memberlevel:info')")
    public Resp<MemberLevel> info(@PathVariable("id") Long id){
		MemberLevel memberLevel = memberLevelService.getById(id);

        return Resp.ok(memberLevel);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('ums:memberlevel:save')")
    public Resp<Object> save(@RequestBody MemberLevel memberLevel){
		memberLevelService.save(memberLevel);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('ums:memberlevel:update')")
    public Resp<Object> update(@RequestBody MemberLevel memberLevel){
		memberLevelService.updateById(memberLevel);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('ums:memberlevel:delete')")
    public Resp<Object> delete(@RequestBody Long[] ids){
		memberLevelService.removeByIds(Arrays.asList(ids));

        return Resp.ok(null);
    }

}
