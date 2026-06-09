package org.example.task13;

public abstract class Component {
    protected double size;
    protected String name;

    public Component(double size, String name) {
        this.size = size;
        this.name = name;
    }

    public abstract void add(Component component) throws ComponentException;

    public abstract void remove(Component component) throws ComponentException;

    public abstract double getSize();

    public abstract Component getChild(int index) throws ComponentException;

    public String getName(){
        return name;
    }

    public abstract String display();
}
