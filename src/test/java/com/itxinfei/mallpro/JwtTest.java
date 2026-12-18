package com.itxinfei.mallpro;

import com.itxinfei.mallpro.modules.app.utils.JwtUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class JwtTest 
{
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(JwtTest.class);
    private JwtUtils jwtUtils;

    @Test
    public void test() {
        String token = jwtUtils.generateToken(1);

        log.info("{}", token);
    }

}
