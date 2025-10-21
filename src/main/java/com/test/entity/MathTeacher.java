package com.test.entity;

import lombok.ToString;
import org.springframework.stereotype.Component;

@ToString
@Component
public class MathTeacher implements Teacher {
    @Override
    public void teach() {
        System.out.println("Teaching Math...");

    }
}
