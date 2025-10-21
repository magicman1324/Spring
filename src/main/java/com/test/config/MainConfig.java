package com.test.config;

import com.test.entity.MathTeacher;
import com.test.entity.Student;
import com.test.entity.Teacher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.test.entity")
public class MainConfig {

}
