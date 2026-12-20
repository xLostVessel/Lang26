//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Ограниченные типы и подстановочный знак
public class NumericFns<T extends Number> {
    T num;

    // Передать конструктору ссылку на числовой объект
    NumericFns(T n) {
        num = n;
    }

    // Возвратить обратную величину
    double reciprocal() {
        return 1 / num.doubleValue();
    }

    // Возвратить дробную часть
    double fraction() {
        return num.doubleValue() - num.intValue();
    }

    // Выяснить, одинаковы ли абсолютные значения двух объектов.
    // Использование подстановочного знака: подходит NumericFns любого числового типа
    boolean absEqual(NumericFns<?> ob) {
        if (Math.abs(num.doubleValue()) == Math.abs(ob.num.doubleValue()))
            return true;
        return false;
    }
}
