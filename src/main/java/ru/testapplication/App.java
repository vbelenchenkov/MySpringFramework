package ru.testapplication;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.testapplication.config.SpringConfig;
import ru.testapplication.service.PersonService;

public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

        PersonService service = context.getBean(PersonService.class);
        System.out.println(service.getPersonName());

        context.close();
    }
}
