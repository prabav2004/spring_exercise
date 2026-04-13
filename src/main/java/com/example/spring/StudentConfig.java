package com.example.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {
    @Bean(name = "stu1")
    public Student getstudent(){
        Student s = new Student();

        s.setStuId(101); 
        s.setStuName("Praba");
        s.setMarks(100);

        return s;
        
    }

    @Bean(name = "clg1")
    public College getcollege(){
        College c = new College();

        c.setC_id(501);
        c.setC_name("ABC College");

        return c;
    }


}
