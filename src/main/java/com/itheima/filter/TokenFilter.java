package com.itheima.filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.util.regex.Pattern;

@Slf4j
//@WebFilter(urlPatterns="/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request=(HttpServletRequest) req;
        HttpServletResponse response=(HttpServletResponse) resp;
        String url = request.getRequestURI();
        if(url.contains("login")){
            log.info("登录请求,直接放行");
            chain.doFilter(request,response);
            return;
        }
        String jwt=request.getHeader("token");
        if(!StringUtils.hasLength(jwt)){
            log.info("获取到的jwt为空,返回错误信息");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return;
        }
        try {
            Claims claims = JwtUtils.parseJWT(jwt);
            Integer empId=Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("解析令牌失败,返回错误结果");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return;
        }
        log.info("令牌合法,放行");
        chain.doFilter(request,response);
        CurrentHolder.remove();
    }

}
