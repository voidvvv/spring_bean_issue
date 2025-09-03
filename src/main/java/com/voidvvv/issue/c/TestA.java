package com.voidvvv.issue.c;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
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
