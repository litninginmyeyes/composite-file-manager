package org.example.task13;

public class File extends Component{

    public File(double size, String name){
        super(size, name);
    }

    @Override
    public void add(Component component) throws ComponentException {
        throw new ComponentException();
    }

    @Override
    public void remove(Component component) throws ComponentException {
        throw new ComponentException();
    }

    @Override
    public double getSize() {
        return size;
    }

    @Override
    public Component getChild(int index) throws ComponentException {
        throw new ComponentException();
    }

    @Override
    public String display() {
        return String.format("\uD83D\uDCC4%s - %.2f КБ", name, size);
    }
}
