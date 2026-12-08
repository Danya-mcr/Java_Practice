package org.example.exceptions;

public interface Eater {
    void toEat(Food food) throws FoodException;

    public static class FoodException extends Exception {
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
