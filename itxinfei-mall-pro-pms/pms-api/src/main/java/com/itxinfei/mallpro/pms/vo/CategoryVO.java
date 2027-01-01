package com.itxinfei.mallpro.pms.vo;

import com.itxinfei.mallpro.pms.entity.Category;
import lombok.Data;

import java.util.List;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/18 22:30
 */
@Data
public class CategoryVO extends Category {

	private List<Category> subs;
}
