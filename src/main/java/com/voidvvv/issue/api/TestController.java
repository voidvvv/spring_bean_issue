package com.voidvvv.issue.api;

import com.voidvvv.issue.service.TestA;
import com.voidvvv.issue.service.TestB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * if we use this controller in non-laze mode, then the application will fail to start due to
 * different version of spring bean
 */
@RestController
//@Lazy
@RequestMapping("/test")
public class TestController {
    @Autowired
    private TestA testA;

    @Autowired
    private TestB testB;

    @GetMapping("/show")
    public String show() {
        StringBuilder sb = new StringBuilder();
        sb.append("show TestA: " + testA.hello() + "\t\n");
        sb.append(System.lineSeparator());
        sb.append("show TestB: " + testB.hello() + "\t");
        sb.append(System.lineSeparator());
        sb.append("show TestB in TestA: " + testA.otherName() + "\t");
        sb.append(System.lineSeparator());
        sb.append("show TestA in TestB: " + testB.otherName() + "\t");
        sb.append(System.lineSeparator());
        return sb.toString();
    }
}
