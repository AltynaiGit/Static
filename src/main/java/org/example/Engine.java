package org.example;

public class Engine {
    void start() {
        class Ignition {
            void print() {
                System.out.println("Engine started");
            }
        }
        Ignition ignition = new Ignition();
        ignition.print();
    }
}
