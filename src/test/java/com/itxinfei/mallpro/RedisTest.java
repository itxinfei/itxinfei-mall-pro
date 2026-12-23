package com.itxinfei.mallpro;

import com.itxinfei.mallpro.common.utils.RedisUtils;
import com.itxinfei.mallpro.modules.sys.entity.SysUserEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class RedisTest 
{
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RedisTest.class);
	private RedisUtils redisUtils;

	@Test
	public void contextLoads() {
		SysUserEntity user = new SysUserEntity();
		user.setEmail("qqq@qq.com");
		redisUtils.set("user", user);

		log.info("{}", ToStringBuilder.reflectionToString(redisUtils.get("user", SysUserEntity.class)));
	}

}
