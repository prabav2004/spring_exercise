package com.example.spring;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		// ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Car car = (Car) context.getBean("car1");

        // System.out.println(car);

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(StudentConfig.class);

		Student s = (Student) context.getBean("stu1");
		System.out.println(s);

		College c = (College) context.getBean("clg1");
		System.out.println(c);

		System.out.println("Student Name: " + c.getS1().getStuName());
        System.out.println("Marks: " + c.getS1().getMarks());
	}

}
