package lab4;

@FunctionalInterface
public interface Tester<T> {
    boolean test(T value);
}
