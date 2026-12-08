package lab4;

public class Storage<T> {
    private final T item;

    public Storage(T item) {
        this.item = item;
    }

    public T get(T alternative) {
        return item != null ? item : alternative;
    }

    @Override
    public String toString() {
        return "Хранилище [" + (item != null ? item : "null") + "]";
    }
}
