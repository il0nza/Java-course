package lab4.interfaces;

@FunctionalInterface
public interface Transformer<T, P> {
    P apply(T value);
}
