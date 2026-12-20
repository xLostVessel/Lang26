//Гончаров В.В. 3.008.2.24
//Глава 14, задание: Ссылка на конструктор
class MyClass {
    private String str;

    // Конструктор, принимающий аргумент
    MyClass(String s) {
        str = s;
    }

    // Стандартный конструктор
    MyClass() {
        str = "";
    }

    // ...
    String getStr() {
        return str;
    }
}
