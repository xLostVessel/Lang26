//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Обобщённый класс с двумя параметрами типов
public class TwoGen<T, V> {
    T ob1;
    V ob2;

    // Передать конструктору ссылки на объекты типов T и V
    TwoGen(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }

    // Отобразить типы T и V
    void showTypes() {
        System.out.println("Тип T - это " + ob1.getClass().getName());
        System.out.println("Тип V - это " + ob2.getClass().getName());
    }

    T getOb1() {
        return ob1;
    }

    V getOb2() {
        return ob2;
    }
}
