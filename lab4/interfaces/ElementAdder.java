package lab4.interfaces;

@FunctionalInterface
public interface ElementAdder<P, T> {
    void add(P collection, T item);
}
