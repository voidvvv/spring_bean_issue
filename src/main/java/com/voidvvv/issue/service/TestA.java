package com.voidvvv.issue.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class TestA {
    @Autowired
    private TestB testB;

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String hello () {
        return "hello A" + this.getName();
    }

    public String otherName () {
        return testB.getName();
    }
}
