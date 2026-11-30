package Task_1.animals.entities;

import org.springframework.stereotype.Component;

@Component
public class Dog {
    private String name;

    public String getName() {
        return name = "Рэкс";
    }

    public void setName(String name) {
        this.name = name;
    }
}
