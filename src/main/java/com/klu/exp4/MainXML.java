package com.klu.exp4;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("student-config.xml");

        Student student = (Student) context.getBean("student");
        student.display();
    }
}
