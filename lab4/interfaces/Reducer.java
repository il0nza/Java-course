package lab4.interfaces;

@FunctionalInterface
public interface Reducer<T> {
    T apply(T acc, T current);
}
