package com.itheima;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
class TliasWebManagementApplicationTests {
@Test
public void testJwt() {
    Map<String, Object> claims = new HashMap<>();
    claims.put("id", 10);
    claims.put("name", "itheima");

    // 1. 生成 JWT（有效期设置为 1 小时，避免测试时过期）
    String jwt = Jwts.builder()
            .signWith(SignatureAlgorithm.HS256, "aXRjYXN0")
            .addClaims(claims)
            .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
            .compact();
    System.out.println("生成的 JWT: " + jwt);

    // 2. 立刻解析（必须传入刚刚生成的 jwt 变量）
    Claims parsedClaims = Jwts.parser()
            .setSigningKey("aXRjYXN0")
            .parseClaimsJws(jwt)
            .getBody();

    System.out.println("解析成功，获取到的数据: " + parsedClaims);
    System.out.println("用户ID: " + parsedClaims.get("id"));
    System.out.println("用户名: " + parsedClaims.get("name"));
}

}
