package org.example.task13;

public class ComponentException extends RuntimeException {
    public ComponentException() {
        super("Операция не поддерживается для этого элемента");
    }
}
