package org.example.data_type;

public interface Eater {
    void toEat(Food food);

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
