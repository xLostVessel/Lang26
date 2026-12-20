//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Реализация обобщённого интерфейса
public class MyClass<T> implements Containment<T> {
    T[] arrayRef;

    MyClass(T[] o) {
        arrayRef = o;
    }

    // Реализовать метод contains()
    public boolean contains(T o) {
        for (T x : arrayRef)
            if (x.equals(o)) return true;
        return false;
    }
}
