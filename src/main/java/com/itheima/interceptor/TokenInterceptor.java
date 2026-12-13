package com.itheima.interceptor;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String url=request.getRequestURI();
        if(url.contains("login")){
            log.info("登录操作,直接放行");
            return true;
        }
        String jwt=request.getHeader("token");
        if(!StringUtils.hasLength(jwt)){
            log.info("获取的令牌为空,返回错误信息");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }
        try{
            JwtUtils.parseJWT(jwt);
        }catch(Exception e){
            e.printStackTrace();
            log.info("解析令牌失败,返回错误信息");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }

        log.info("令牌合法,放行");
        return true;
    }
}
