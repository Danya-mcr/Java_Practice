package Task_2.domain;

import Task_2.entities.Lawn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    private Lawn lawn;

    @Autowired
    public Controller(Lawn lawn) {
        this.lawn = lawn;
    }

    @GetMapping("/lawn")
    public String get() {
        return lawn.getAllAnimal();
    }
}
