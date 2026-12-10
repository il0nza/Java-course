package lab4;

@FunctionalInterface
public interface Reducer<T> {
    T apply(T acc, T current);
}
