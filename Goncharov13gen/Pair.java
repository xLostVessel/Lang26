//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Параметр типа, ограниченный другим параметром
public class Pair<T, V extends T> {
    T first;
    V second;

    Pair(T a, V b) {
        first = a;
        second = b;
    }

    T getFirst() { return first; }

    V getSecond() { return second; }
}
