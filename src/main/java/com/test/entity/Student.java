package com.test.entity;

import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@ToString
@Component
public class Student {
    @Autowired
    private Teacher teacher;
}


