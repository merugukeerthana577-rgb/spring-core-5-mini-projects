package com.student.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.student.model.Employee;

public class MainApp {
    public static void main(String[] args) {

        ApplicationContext ctx =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        Employee e1 = (Employee) ctx.getBean("emp1");
        Employee e2 = (Employee) ctx.getBean("emp2");

        e1.print();
        e2.print();
    }
}
