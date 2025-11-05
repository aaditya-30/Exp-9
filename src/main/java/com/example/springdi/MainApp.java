package com.example.springdi;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Initialize Spring container using Java config
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve bean from Spring container
        Student student = context.getBean(Student.class);

        // Use the bean
        student.showDetails();

        context.close();
    }
}
