//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Примеры обобщений (главный класс)
public class Pr13 {
    public static void main(String[] args) {
        System.out.println("Глава 13. Обобщения\n");

        genDemo();
        // simpGen();
        // boundsDemo();
        // pairDemo();
        // wildcardDemo();
        // useBoundedWildcard();
        // genericMethodDemo();
        // genConsDemo();
        // genIFDemo();
        // genQDemo();          // упражнение 13.1
        // rawDemo();
        // diamondAndVar();
    }

    //Глава 13, задание: Демонстрация использования обобщённого класса
    static void genDemo() {
        // Создать ссылку Gen для Integer
        Gen<Integer> iOb;

        // Создать объект Gen<Integer> и присвоить iOb ссылку на него.
        // Обратите внимание на использование автоупаковки для
        // инкапсуляции значения 88 в объекте Integer
        iOb = new Gen<Integer>(88);

        // Отобразить тип данных, используемый iOb
        iOb.showType();

        // Получить значение iOb. Обратите внимание,
        // что приведение типов здесь не требуется
        int v = iOb.getOb();
        System.out.println("Значение: " + v);
        System.out.println();

        // Создать объект Gen для String
        Gen<String> strOb = new Gen<String>("Тестирование обобщений");

        // Отобразить тип данных, используемый strOb
        strOb.showType();

        // Получить значение strOb. Снова обратите внимание,
        // что приведение типов здесь не требуется
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        // Обобщения работают только со ссылочными типами:
        // Gen<int> intOb = new Gen<int>(53); // Ошибка, нельзя использовать примитивный тип

        // Обобщённые типы различаются на основе их аргументов типов:
        // iOb = strOb; // Ошибка!
    }

    //Глава 13, задание: Демонстрация использования TwoGen
    static void simpGen() {
        TwoGen<Integer, String> tgObj =
                new TwoGen<Integer, String>(88, "Обобщения");

        // Отобразить типы
        tgObj.showTypes();

        // Получить и отобразить значения
        int v = tgObj.getOb1();
        System.out.println("значение: " + v);

        String str = tgObj.getOb2();
        System.out.println("значение: " + str);
    }

    //Глава 13, задание: Ограниченные типы
    static void boundsDemo() {
        NumericFns<Integer> iOb = new NumericFns<Integer>(5);
        System.out.println("Обратная величина iOb - " + iOb.reciprocal());
        System.out.println("Дробная часть iOb - " + iOb.fraction());
        System.out.println();

        NumericFns<Double> dOb = new NumericFns<Double>(5.25);
        System.out.println("Обратная величина dOb - " + dOb.reciprocal());
        System.out.println("Дробная часть dOb - " + dOb.fraction());

        // Следующий код не скомпилируется, т.к. String
        // не является подклассом Number
        // NumericFns<String> strOb = new NumericFns<String>("Ошибка!");
    }

    //Глава 13, задание: Параметр типа, ограниченный другим параметром типа
    static void pairDemo() {
        // Допустимо, потому что T и V относятся к типу Integer
        Pair<Integer, Integer> x = new Pair<Integer, Integer>(1, 2);

        // Допустимо, потому что Integer является подклассом Number
        Pair<Number, Integer> y = new Pair<Number, Integer>(10.4, 12);

        // Ошибка из-за того, что String не является подклассом Number
        // Pair<Number, String> z = new Pair<Number, String>(10.4, "12");

        System.out.println("x: " + x.getFirst() + ", " + x.getSecond());
        System.out.println("y: " + y.getFirst() + ", " + y.getSecond());
    }

    //Глава 13, задание: Демонстрация использования подстановочного знака
    static void wildcardDemo() {
        NumericFns<Integer> iOb = new NumericFns<Integer>(6);
        NumericFns<Double> dOb = new NumericFns<Double>(-6.0);
        NumericFns<Long> lOb = new NumericFns<Long>(5L);

        System.out.println("Сравнение iOb и dOb.");
        if (iOb.absEqual(dOb))
            System.out.println("Абсолютные значения совпадают.");
        else
            System.out.println("Абсолютные значения отличаются.");

        System.out.println();

        System.out.println("Сравнение iOb и lOb.");
        if (iOb.absEqual(lOb))
            System.out.println("Абсолютные значения совпадают.");
        else
            System.out.println("Абсолютные значения отличаются.");
    }

    //Глава 13, задание: Ограниченные аргументы с подстановочными знаками.
    // Здесь ? будет соответствовать A или любому
    // производному от A классу
    static void test(Gen<? extends A> o) {
        // ...
        System.out.println("Метод test() вызван для " + o.getOb().getClass().getName());
    }

    static void useBoundedWildcard() {
        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();

        Gen<A> w = new Gen<A>(a);
        Gen<B> w2 = new Gen<B>(b);
        Gen<C> w3 = new Gen<C>(c);
        Gen<D> w4 = new Gen<D>(d);

        // Допустимые вызовы метода test()
        test(w);
        test(w2);
        test(w3);

        // Метод test() нельзя вызывать с w4,
        // поскольку w4 не является объектом класса,
        // производного от A
        // test(w4); // Ошибка!
    }

    //Глава 13, задание: Демонстрация использования простого обобщённого метода.
    // Выяснить, совпадает ли содержимое массивов
    static <T extends Comparable<T>, V extends T> boolean arraysEqual(T[] x, V[] y) {
        // Если длины массивов отличаются, то отличается и содержимое массивов
        if (x.length != y.length) return false;

        for (int i = 0; i < x.length; i++)
            if (!x[i].equals(y[i])) return false; // массивы отличаются

        return true; // содержимое массивов совпадает
    }

    static void genericMethodDemo() {
        Integer[] nums = {1, 2, 3, 4, 5};
        Integer[] nums2 = {1, 2, 3, 4, 5};
        Integer[] nums3 = {1, 2, 7, 4, 5};
        Integer[] nums4 = {1, 2, 7, 4, 5, 6};

        if (arraysEqual(nums, nums))
            System.out.println("nums совпадает с nums");
        if (arraysEqual(nums, nums2))
            System.out.println("nums совпадает с nums2");
        if (arraysEqual(nums, nums3))
            System.out.println("nums совпадает с nums3");
        if (arraysEqual(nums, nums4))
            System.out.println("nums совпадает с nums4");

        // Создать массив элементов Double
        Double[] dvals = {1.1, 2.2, 3.3, 4.4, 5.5};

        // Показанный ниже код не скомпилируется, поскольку
        // типы nums и dvals не совпадают
        // if (arraysEqual(nums, dvals))
        //     System.out.println("nums совпадает с dvals");
    }

    //Глава 13, задание: Использование обобщённого конструктора
    static void genConsDemo() {
        Summation ob = new Summation(4.0);
        System.out.println("Сумма чисел от 0 до 4.0 равна " + ob.getSum());
    }

    //Глава 13, задание: Пример использования обобщённого интерфейса
    static void genIFDemo() {
        Integer[] x = {1, 2, 3};
        MyClass<Integer> ob = new MyClass<Integer>(x);

        if (ob.contains(2))
            System.out.println("2 содержится в ob");
        else
            System.out.println("2 НЕ содержится в ob");

        if (ob.contains(5))
            System.out.println("5 содержится в ob");
        else
            System.out.println("5 НЕ содержится в ob");

        // Следующий код недопустим, потому что ob является
        // реализацией Containment для Integer, а 9.25 - значение Double
        // if (ob.contains(9.25))
        //     System.out.println("9.25 содержится в ob");
    }

    //Глава 13, задание: Упражнение 13.1. Демонстрация использования класса обобщённой очереди
    static void genQDemo() {
        // Создать очередь элементов Integer
        Integer[] iStore = new Integer[10];
        GenQueue<Integer> q = new GenQueue<Integer>(iStore);
        Integer iVal;

        System.out.println("Демонстрация очереди элементов Integer.");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Добавление " + i + " в очередь q.");
                q.put(i); // добавить целочисленное значение в q
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();

        try {
            for (int i = 0; i < 5; i++) {
                System.out.print("Получение следующего элемента Integer из q: ");
                iVal = q.get();
                System.out.println(iVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();

        // Создать очередь элементов Double
        Double[] dStore = new Double[10];
        GenQueue<Double> q2 = new GenQueue<Double>(dStore);
        Double dVal;

        System.out.println("Демонстрация очереди элементов Double.");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Добавление " + (double) i / 2 + " в очередь q2.");
                q2.put((double) i / 2); // добавить значение типа double в q2
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();

        try {
            for (int i = 0; i < 5; i++) {
                System.out.print("Получение следующего элемента Double из q2: ");
                dVal = q2.get();
                System.out.println(dVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
    }

    //Глава 13, задание: Использование низкоуровневого типа
    @SuppressWarnings({"rawtypes", "unchecked"})
    static void rawDemo() {
        // Создать объект Gen для Integer
        Gen<Integer> iOb = new Gen<Integer>(88);

        // Создать объект Gen для String
        Gen<String> strOb = new Gen<String>("Тестирование обобщений");

        // Создать низкоуровневый объект Gen и передать ему значение Double
        Gen raw = new Gen(98.6);

        // Здесь требуется приведение типов, т.к. тип неизвестен
        double d = (Double) raw.getOb();
        System.out.println("значение: " + d);

        // Использование низкоуровневого типа может привести
        // к исключениям времени выполнения:
        // int i = (Integer) raw.getOb(); // ошибка времени выполнения!

        // Это присваивание нарушает безопасность типов
        strOb = raw; // допустимо, но потенциально неправильно
        // String str = strOb.getOb(); // ошибка времени выполнения

        // Это присваивание также нарушает безопасность типов
        raw = iOb; // допустимо, но потенциально неправильно
        // d = (Double) raw.getOb(); // ошибка времени выполнения
    }

    //Глава 13, задание: Выведение типов с помощью ромбовидной операции и var
    static void diamondAndVar() {
        // Ромбовидная операция <>: аргументы типов выводятся компилятором
        TwoGen<Integer, String> tgOb = new TwoGen<>(42, "testing");
        tgOb.showTypes();

        // Выведение типов локальных переменных (var) и обобщения
        var tgOb2 = new TwoGen<Integer, String>(42, "testing");
        System.out.println(tgOb2.getOb1() + " " + tgOb2.getOb2());
    }
}
