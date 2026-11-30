package Task_2.entities;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Lawn {
    private Cat cat;
    private Dog dog;
    private Parrot parrot;

    @Autowired
    public Lawn(Cat cat, Dog dog, @Qualifier("parrot-kesha") Parrot parrot) {
        this.cat = cat;
        this.dog = dog;
        this.parrot = parrot;
    }

    public String getAllAnimal() {
        return cat.getName() + ", " + dog.getName() + ", " + parrot.getName();
    }
}
