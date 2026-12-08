package org.example.combinations;

public class A {
    B b;

    interface I { }

    public I C() {
        return new I() {
            interface I2 {
                static class D {

                }
            }
        };
    }
}
