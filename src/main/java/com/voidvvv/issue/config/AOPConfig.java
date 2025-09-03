package com.voidvvv.issue.config;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AOPConfig {

    @Pointcut("execution(* com.voidvvv.issue.c.*.*(..))" )
    public void pointCut() {}

    @Before("pointCut()")
    public void before() {
        System.out.println("AOP before");
    }
}
