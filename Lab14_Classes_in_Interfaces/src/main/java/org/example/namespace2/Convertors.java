package org.example.namespace2;

public interface Convertors {
    static class Convertor1 implements Convertor {
        public String convert(Object arg) { return "Convertor1"; }
    }

    static class Convertor2 implements Convertor {
        public String convert(Object arg) { return "Convertor2"; }
    }

    static class Convertor3 implements Convertor {
        public String convert(Object arg) { return "Convertor3"; }
    }
}
