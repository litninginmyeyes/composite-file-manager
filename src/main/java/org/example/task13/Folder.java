package org.example.task13;

import java.util.ArrayList;

public class Folder extends Component{

    private ArrayList<Component> items = new ArrayList<>();

    public Folder(String name){
        super(0, name);
    }

    @Override
    public void add(Component component) throws ComponentException {
        items.add(component);
    }

    @Override
    public void remove(Component component) throws ComponentException {
        items.remove(component);
    }

    @Override
    public double getSize() {
        double sum = 0;
        for (int i = 0; i <items.size(); i++)
            sum += items.get(i).getSize();
        return sum;
    }

    @Override
    public Component getChild(int index) throws ComponentException {
        return items.get(index);
    }

    @Override
    public String display() {
        return String.format("\uD83D\uDCC1%s - %.2f КБ", name, getSize());
    }
}
