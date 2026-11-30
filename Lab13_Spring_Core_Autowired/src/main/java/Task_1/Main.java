package Task_1;

import Task_1.entities.Lawn;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext("Task_1.entities");

        Lawn lawn = context.getBean(Lawn.class);
        lawn.getAllAnimal();
    }
}