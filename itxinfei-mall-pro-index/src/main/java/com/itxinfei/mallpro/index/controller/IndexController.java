package com.itxinfei.mallpro.index.controller;

import com.itxinfei.mallpro.core.bean.Resp;
import com.itxinfei.mallpro.index.service.IndexService;
import com.itxinfei.mallpro.pms.entity.Category;
import com.itxinfei.mallpro.pms.vo.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/17 22:17
 */
@RestController
@RequestMapping("/index")
public class IndexController {
	@Autowired
	private IndexService indexService;

	@GetMapping("/cates")
	public Resp<List<Category>> queryLevel1Categories() {
		List<Category> categories = indexService.queryLevel1Categories();
		return Resp.ok(categories);
	}

	@GetMapping("/cates/{pid}")
	public Resp<List<CategoryVO>> queryCategoryVO(@PathVariable("pid")Long pid){
		return indexService.queryCategoryVO(pid);
	}

	@GetMapping("/main")
	public String testMain() throws InterruptedException {
		return indexService.testMain();
	}

	@GetMapping("/sub")
	public String testSub() {
		return indexService.testSub();
	}

}
