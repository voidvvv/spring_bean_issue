package com.voidvvv.issue.config;

import com.voidvvv.issue.c.TestA;
import com.voidvvv.issue.c.TestB;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class BugPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if (TestA.class.isAssignableFrom(bean.getClass())) {
            System.out.println("Modifying TestA bean before initialization");
            return new TestA(); // replace class
        }
        if (TestB.class.isAssignableFrom(bean.getClass())) {
            System.out.println("Modifying TestB bean before initialization");
            return new TestB(); // replace class
        }
        return bean; // return original bean
    }
}
