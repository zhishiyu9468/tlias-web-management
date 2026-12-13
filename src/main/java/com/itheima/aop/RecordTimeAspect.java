package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {
    @Around("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    public Object recordTime(ProceedingJoinPoint pjp ) throws Throwable {
        Long start =System.currentTimeMillis();
        Object result =pjp.proceed();
        Long end=System.currentTimeMillis();
        log.info("方法执行耗时:{}毫秒",end-start);
        return result;
    }
}
