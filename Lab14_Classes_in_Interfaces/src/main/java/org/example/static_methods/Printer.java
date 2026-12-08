package org.example.static_methods;

interface Printer {
    void print(String text);

    static Printer A() {
        return text -> System.out.println(text);
    }

    static Printer B() {
        return text -> System.out.print(text);
    }

    static Printer C() {
        return text -> System.out.println("\t" + text);
    }
}
