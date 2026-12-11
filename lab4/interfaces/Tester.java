package lab4.interfaces;

@FunctionalInterface
public interface Tester<T> {
    boolean test(T value);
}
