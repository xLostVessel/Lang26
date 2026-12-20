//Гончаров В.В. 3.008.2.24
//Глава 14, задание: Ссылка на метод экземпляра
class MyIntNum {
    private int v;

    MyIntNum(int x) {
        v = x;
    }

    int getNum() {
        return v;
    }

    // Возвращает true, если n является делителем v
    boolean isFactor(int n) {
        return (v % n) == 0;
    }
}
