//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Простой обобщённый класс
public class Gen<T> {
    T ob; // объявить объект типа T

    // Передать конструктору ссылку на объект типа T
    Gen(T o) {
        ob = o;
    }

    // Возвратить ob
    T getOb() {
        return ob;
    }

    // Отобразить тип T
    void showType() {
        System.out.println("Тип T - это " + ob.getClass().getName());
    }
}
