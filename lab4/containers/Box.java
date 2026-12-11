package lab4.containers;

public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public Box(T item) {
        this.item = item;
    }

    public boolean isFull() {
        return item != null;
    }

    public void put(T item) {
        if (isFull()) {
            throw new IllegalStateException("Нельзя положить объект, коробка уже заполнена!");
        }
        this.item = item;
    }

    public T get() {
        T temp = this.item;
        this.item = null;
        return temp;
    }

    @Override
    public String toString() {
        return isFull() ? "Коробка [" + item + "]" : "Коробка [пусто]";
    }
}
