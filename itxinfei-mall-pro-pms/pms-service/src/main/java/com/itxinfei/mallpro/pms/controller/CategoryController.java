package com.itxinfei.mallpro.pms.controller;

import java.util.Arrays;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itxinfei.mallpro.core.bean.PageVo;
import com.itxinfei.mallpro.core.bean.QueryCondition;
import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.pms.entity.Category;
import com.itxinfei.mallpro.pms.service.CategoryService;
import com.itxinfei.mallpro.pms.vo.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 商品三级分类
 *
 * @author itxinfei（心飞为你飞）
 * @since 2020-01-10 04:05:29
 */

@RestController
@RequestMapping("pms/category")
public class CategoryController {
	@Autowired
	private CategoryService categoryService;

	@GetMapping("{pid}")
	public ResponseEntity<List<CategoryVO>> queryCategoryVO(@PathVariable("pid")Long pid) {
		List<CategoryVO> categoryVOS = categoryService.queryCategoryVO(pid);
		return ResponseEntity.ok(categoryVOS);
	}

	@GetMapping
	public Resp<List<Category>> queryCategoryByPidOrLevel(@RequestParam(value = "parentCid", required = false) Long parentCid, @RequestParam(value = "level", defaultValue = "0") Integer level) {
		// 如果没传level,则level默认=0,即查询全部
		List<Category> categories = categoryService.list(new LambdaQueryWrapper<Category>()
				.eq(level != 0, Category::getCatLevel, level)
				.eq(parentCid != null, Category::getParentCid, parentCid));
		return Resp.ok(categories);
	}

	/**
	 * 列表
	 */

	@GetMapping("/list")
	@PreAuthorize("hasAuthority('pms:category:list')")
	public Resp<PageVo> list(QueryCondition queryCondition) {
		PageVo page = categoryService.queryPage(queryCondition);

		return Resp.ok(page);
	}

	/**
	 * 信息
	 */

	@GetMapping("/info/{catId}")
	@PreAuthorize("hasAuthority('pms:category:info')")
	public Resp<Category> info(@PathVariable("catId") Long catId) {
		Category category = categoryService.getById(catId);

		return Resp.ok(category);
	}

	/**
	 * 保存
	 */

	@PostMapping("/save")
	@PreAuthorize("hasAuthority('pms:category:save')")
	public Resp<Object> save(@RequestBody Category category) {
		categoryService.save(category);

		return Resp.ok(null);
	}

	/**
	 * 修改
	 */

	@PostMapping("/update")
	@PreAuthorize("hasAuthority('pms:category:update')")
	public Resp<Object> update(@RequestBody Category category) {
		categoryService.updateById(category);

		return Resp.ok(null);
	}

	/**
	 * 删除
	 */

	@PostMapping("/delete")
	@PreAuthorize("hasAuthority('pms:category:delete')")
	public Resp<Object> delete(@RequestBody Long[] catIds) {
		categoryService.removeByIds(Arrays.asList(catIds));

		return Resp.ok(null);
	}

}
