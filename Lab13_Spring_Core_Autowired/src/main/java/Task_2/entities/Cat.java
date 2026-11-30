package Task_2.entities;

import org.springframework.stereotype.Component;

@Component
public class Cat {
    private String name = "Барсик";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
