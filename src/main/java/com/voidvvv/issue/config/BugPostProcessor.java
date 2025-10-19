package com.voidvvv.issue.config;

import com.voidvvv.issue.service.TestA;
import com.voidvvv.issue.service.TestB;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class BugPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {

        if (bean instanceof TestA) {
            System.out.println("Modifying TestA bean before initialization");
            TestA testA = (TestA) bean;
            if (testA.getName() == null) {
                testA.setName("DefaultNameFromPostProcessor-A");
            }
        }

        if (bean instanceof TestB) {
            System.out.println("Modifying TestB bean before initialization");
            TestB testB = (TestB) bean;
            if (testB.getName() == null) {
                testB.setName("DefaultNameFromPostProcessor-B");
            }
        }

        return bean;
    }
}
