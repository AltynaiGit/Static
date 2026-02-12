package org.example;

public class Main {
    static void main() {
    Phone phone = new Phone();
    Phone.Display display = phone.new Display();
    display.print();
    }
}
