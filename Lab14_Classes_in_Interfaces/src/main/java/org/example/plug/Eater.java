package org.example.plug;

public interface Eater {
    void toEat(Food food) throws FoodException;

    static class MockEater implements Eater {
        @Override
        public void toEat(Food food) throws FoodException {
            System.out.println("Mocking eater ...");
        }
    }

    public class FoodException extends Exception {
        //...
    }

    static class Food {
        private final String id;

        public Food(String id) {
            this.id = id;
        }

        public String getId() {
            return id;
        }
    }
}
