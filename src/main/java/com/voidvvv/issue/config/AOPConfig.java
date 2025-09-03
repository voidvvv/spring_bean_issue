package com.voidvvv.issue.config;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AOPConfig {

    @Pointcut("execution(* com.voidvvv.issue.service.*.*(..))" )
    public void pointCut() {}

    @Before("pointCut()")
    public void before() {
        System.out.println("AOP before");
    }
}
