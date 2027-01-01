package com.itxinfei.mallpro.pms.controller;

import java.util.Arrays;
import java.util.List;

import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.pms.entity.AttrGroup;
import com.itxinfei.mallpro.pms.service.AttrGroupService;
import com.itxinfei.mallpro.pms.vo.GroupVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 属性分组
 * @author itxinfei（心飞为你飞）
 * @since  2020-01-10 04:05:29
 */

@RestController
@RequestMapping("pms/attrgroup")
public class AttrGroupController {
    @Autowired
    private AttrGroupService attrGroupService;

	@GetMapping("/withattrs/cat/{catId}")
	public Resp<List<GroupVO>> queryByCid(@PathVariable("catId")Long cid){

		List<GroupVO> attrGroupVOs = this.attrGroupService.queryByCid(cid);
		return Resp.ok(attrGroupVOs);
	}

	@GetMapping("/withattr/{gid}")
	public Resp<GroupVO> queryGroupByGid(@PathVariable("gid")Long gid) {
		GroupVO groupVO = attrGroupService.queryGroupByGid(gid);
		return Resp.ok(groupVO);
	}

    @GetMapping("{catId}")
    public Resp<PageVo> queryGroupByPage(QueryCondition queryCondition,@PathVariable("catId")Long catId) {
        PageVo page = attrGroupService.queryGroupByPage(queryCondition,catId);
        return Resp.ok(page);
    }

    /**
     * 列表
     */

    @GetMapping("/list")
    @PreAuthorize("hasAuthority('pms:attrgroup:list')")
    public Resp<PageVo> list(QueryCondition queryCondition) {
        PageVo page = attrGroupService.queryPage(queryCondition);

        return Resp.ok(page);
    }

    /**
     * 信息
     */

    @GetMapping("/info/{attrGroupId}")
    @PreAuthorize("hasAuthority('pms:attrgroup:info')")
    public Resp<AttrGroup> info(@PathVariable("attrGroupId") Long attrGroupId){
		AttrGroup attrGroup = attrGroupService.getById(attrGroupId);

        return Resp.ok(attrGroup);
    }

    /**
     * 保存
     */

    @PostMapping("/save")
    @PreAuthorize("hasAuthority('pms:attrgroup:save')")
    public Resp<Object> save(@RequestBody AttrGroup attrGroup){
		attrGroupService.save(attrGroup);

        return Resp.ok(null);
    }

    /**
     * 修改
     */

    @PostMapping("/update")
    @PreAuthorize("hasAuthority('pms:attrgroup:update')")
    public Resp<Object> update(@RequestBody AttrGroup attrGroup){
		attrGroupService.updateById(attrGroup);

        return Resp.ok(null);
    }

    /**
     * 删除
     */

    @PostMapping("/delete")
    @PreAuthorize("hasAuthority('pms:attrgroup:delete')")
    public Resp<Object> delete(@RequestBody Long[] attrGroupIds){
		attrGroupService.removeByIds(Arrays.asList(attrGroupIds));

        return Resp.ok(null);
    }

}
