package com.student.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.student.model.Student;

public class MainApp {
    public static void main(String[] args) {
        // Load Spring configuration
        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get student beans
        Student s1 = (Student) ctx.getBean("student1");
        Student s2 = (Student) ctx.getBean("student2");

        // Print student details
        s1.print();
        s2.print();
    }
}
