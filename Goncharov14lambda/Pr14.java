//Гончаров В.В. 3.008.2.24
//Глава 14, задание: Примеры лямбда-выражений и ссылок на методы (главный класс)
import java.io.*;
import java.util.function.Predicate;

public class Pr14 {
    public static void main(String[] args) {
        System.out.println("Глава 14. Лямбда-выражения и ссылки на методы\n");

        lambdaDemo();
        // lambdaDemo2();
        // lambdaDemo3();
        // blockLambdaDemo();
        // genericFunctionalInterfaceDemo();
        // lambdaArgumentDemo();      // упражнение 14.1
        // varCapture();
        // lambdaExceptionDemo();
        // lambdaArrayParam();
        // methodRefDemo();
        // methodRefDemo2();
        // methodRefDemo3();
        // constructorRefDemo();
        // usePredicateInterface();
    }

    //Глава 14, задание: Демонстрация использования простого лямбда-выражения
    static void lambdaDemo() {
        MyValue myVal; // объявить ссылку на интерфейс

        // Здесь лямбда-выражение представляет собой константное выражение.
        // Когда оно присваивается myVal, конструируется экземпляр класса,
        // в котором лямбда-выражение реализует метод getValue() из MyValue
        myVal = () -> 98.6;

        // Вызвать метод getValue(), предоставляемый ранее
        // присвоенным лямбда-выражением
        System.out.println("Постоянное значение: " + myVal.getValue());

        // Создать параметризованное лямбда-выражение и присвоить
        // его ссылке на экземпляр реализации MyParamValue.
        // Это лямбда-выражение возвращает обратную величину своего аргумента
        MyParamValue myPval = (n) -> 1.0 / n;

        // Вызвать getValue(v) через ссылку myPval
        System.out.println("Обратная величина 4 равна " + myPval.getValue(4.0));
        System.out.println("Обратная величина 8 равна " + myPval.getValue(8.0));

        // Лямбда-выражение должно быть совместимым с методом, определённым
        // в функциональном интерфейсе. Следующие строки ошибочны:
        // myVal = () -> "three";       // Ошибка! String несовместим с double
        // myPval = () -> Math.random(); // Ошибка! Требуется параметр
    }

    //Глава 14, задание: Использование одного и того же функционального интерфейса
    // с тремя разными лямбда-выражениями
    static void lambdaDemo2() {
        // Это лямбда-выражение определяет, является ли одно число делителем другого
        NumericTest isFactor = (n, d) -> (n % d) == 0;

        if (isFactor.test(10, 2))
            System.out.println("2 является делителем 10");
        if (!isFactor.test(10, 3))
            System.out.println("3 не является делителем 10");
        System.out.println();

        // Это лямбда-выражение возвращает true, если
        // первый аргумент меньше второго
        NumericTest lessThan = (n, m) -> (n < m);

        if (lessThan.test(2, 10))
            System.out.println("2 меньше 10");
        if (!lessThan.test(10, 2))
            System.out.println("10 не меньше 2");
        System.out.println();

        // Это лямбда-выражение возвращает true, если абсолютные
        // величины аргументов равны
        NumericTest absEqual = (n, m) -> (n < 0 ? -n : n) == (m < 0 ? -m : m);

        if (absEqual.test(4, -4))
            System.out.println("Абсолютные величины 4 и -4 равны");
        if (!absEqual.test(4, -5))
            System.out.println("Абсолютные величины 4 и -5 не равны");
        System.out.println();
    }

    //Глава 14, задание: Лямбда-выражение для строк
    static void lambdaDemo3() {
        // Это лямбда-выражение определяет, содержится
        // ли одна строка внутри другой
        StringTest isIn = (a, b) -> a.indexOf(b) != -1;

        String str = "Это тест";

        System.out.println("Проверяемая строка: " + str);

        if (isIn.test(str, "Это"))
            System.out.println("'Это' найдено.");
        else
            System.out.println("'Это' не найдено.");

        if (isIn.test(str, "xyz"))
            System.out.println("'xyz' найдено.");
        else
            System.out.println("'xyz' не найдено.");
    }

    //Глава 14, задание: Блочное лямбда-выражение, которое находит наименьший
    // положительный делитель значения типа int
    static void blockLambdaDemo() {
        // Это блочное лямбда-выражение возвращает наименьший
        // положительный делитель значения
        NumericFunc smallestF = (n) -> {
            int result = 1;

            // Получить абсолютное значение n
            n = n < 0 ? -n : n;

            for (int i = 2; i <= n / i; i++)
                if ((n % i) == 0) {
                    result = i;
                    break;
                }

            return result;
        };

        System.out.println("Наименьший делитель 12 равен " + smallestF.func(12));
        System.out.println("Наименьший делитель 11 равен " + smallestF.func(11));
    }

    //Глава 14, задание: Использование обобщённого функционального интерфейса
    static void genericFunctionalInterfaceDemo() {
        // Это лямбда-выражение определяет, является
        // ли одно целое число делителем другого
        SomeTest<Integer> isFactor = (n, d) -> (n % d) == 0;

        if (isFactor.test(10, 2))
            System.out.println("2 является делителем 10");
        System.out.println();

        // Это лямбда-выражение определяет, является
        // ли одно число типа Double делителем другого
        SomeTest<Double> isFactorD = (n, d) -> (n % d) == 0;

        if (isFactorD.test(212.0, 4.0))
            System.out.println("4.0 является делителем 212.0");
        System.out.println();

        // Это лямбда-выражение определяет, является
        // ли одна строка частью другой
        SomeTest<String> isIn = (a, b) -> a.indexOf(b) != -1;

        String str = "Обобщённый функциональный интерфейс";

        System.out.println("Проверяемая строка: " + str);

        if (isIn.test(str, "face"))
            System.out.println("'face' найдено.");
        else
            System.out.println("'face' не найдено.");

        if (isIn.test(str, "интерфейс"))
            System.out.println("'интерфейс' найдено.");
        else
            System.out.println("'интерфейс' не найдено.");
    }

    //Глава 14, задание: Упражнение 14.1. Использование лямбда-выражения в качестве аргумента метода.
    // Типом первого параметра этого метода является функциональный интерфейс.
    // Таким образом, ему можно передавать ссылку на любой экземпляр данного
    // интерфейса, включая экземпляр, созданный лямбда-выражением.
    // Второй параметр задаёт строку, с которой нужно работать
    static String changeStr(StringFunc sf, String s) {
        return sf.func(s);
    }

    static void lambdaArgumentDemo() {
        String inStr = "Лямбда-выражения расширяют Java";
        String outStr;

        System.out.println("Входная строка: " + inStr);

        // Определить лямбда-выражение, которое меняет
        // порядок следования символов в строке на противоположный
        // и присвоить его переменной ссылки на StringFunc
        StringFunc reverse = (str) -> {
            String result = "";
            for (int i = str.length() - 1; i >= 0; i--)
                result += str.charAt(i);
            return result;
        };

        // Передать reverse в первом аргументе changeStr().
        // Передать входную строку во втором аргументе
        outStr = changeStr(reverse, inStr);
        System.out.println("Инвертированная строка: " + outStr);

        // Это лямбда-выражение заменяет пробелы дефисами.
        // Оно встроено непосредственно в вызов changeStr()
        outStr = changeStr((str) -> str.replace(' ', '-'), inStr);
        System.out.println("Строка с заменёнными пробелами: " + outStr);

        // Это блочное лямбда-выражение инвертирует регистр букв в строке.
        // Оно тоже встроено непосредственно в вызов changeStr()
        outStr = changeStr((str) -> {
            String result = "";
            char ch;
            for (int i = 0; i < str.length(); i++) {
                ch = str.charAt(i);
                if (Character.isUpperCase(ch))
                    result += Character.toLowerCase(ch);
                else
                    result += Character.toUpperCase(ch);
            }
            return result;
        }, inStr);
        System.out.println("Строка с инвертированным регистром: " + outStr);
    }

    //Глава 14, задание: Пример захвата локальной переменной из объемлющей области видимости
    static void varCapture() {
        // Локальная переменная, которая может быть захвачена
        int num = 10;

        MyFunc myLambda = (n) -> {
            // Использовать num подобным образом разрешено.
            // Переменная num не модифицируется
            int v = num + n;

            // Однако следующая строка кода недопустима из-за того, что в ней
            // предпринимается попытка модифицировать значение num
            // num++;

            return v;
        };

        // Использовать лямбда-выражение. Отобразится число 18
        System.out.println(myLambda.func(8));

        // Следующая строка кода тоже вызовет ошибку, потому что в ней
        // устраняется фактически финальное состояние num
        // num = 9;
    }

    //Глава 14, задание: Генерация исключений в лямбда-выражениях
    static void lambdaExceptionDemo() {
        // Это блочное лямбда-выражение может сгенерировать исключение IOException.
        // Следовательно, IOException должно быть указано в конструкции throws
        // метода ioAction() в MyIOAction
        MyIOAction myIO = (rdr) -> {
            int ch = rdr.read(); // может сгенерировать исключение IOException
            System.out.println("Прочитан символ: " + (char) ch);
            return true;
        };

        try {
            myIO.ioAction(new StringReader("Java"));
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 14, задание: Параметр лямбда-выражения, являющийся массивом
    static void lambdaArrayParam() {
        // Тип v выводится как Double[]
        MyTransform<Double> sqrts = (v) -> {
            for (int i = 0; i < v.length; i++) v[i] = Math.sqrt(v[i]);
        };

        Double[] vals = {4.0, 9.0, 16.0, 25.0};
        sqrts.transform(vals);
        for (Double d : vals) System.out.print(d + " ");
        System.out.println();
    }

    //Глава 14, задание: Демонстрация использования ссылки на статический метод.
    // Типом первого параметра этого метода является
    // функциональный интерфейс. Следовательно, ему можно передать
    // ссылку на любой экземпляр этого интерфейса,
    // включая ссылку на метод
    static boolean numTest(IntPredicate p, int v) {
        return p.test(v);
    }

    static void methodRefDemo() {
        boolean result;

        // Передать numTest() ссылку на метод isPrime
        result = numTest(MyIntPredicates::isPrime, 17);
        if (result) System.out.println("17 - простое число.");

        // Передать numTest() ссылку на метод isEven
        result = numTest(MyIntPredicates::isEven, 12);
        if (result) System.out.println("12 - чётное число.");

        // Передать numTest() ссылку на метод isPositive
        result = numTest(MyIntPredicates::isPositive, 11);
        if (result) System.out.println("11 - положительное число.");
    }

    //Глава 14, задание: Демонстрация использования ссылки на метод экземпляра
    static void methodRefDemo2() {
        boolean result;

        MyIntNum myNum = new MyIntNum(12);
        MyIntNum myNum2 = new MyIntNum(16);

        // Создать ссылку на метод isFactor экземпляра myNum
        IntPredicate ip = myNum::isFactor;

        // Использовать её для вызова isFactor() через test()
        result = ip.test(3);
        if (result) System.out.println("3 является делителем " + myNum.getNum());

        // Создать ссылку на метод isFactor экземпляра myNum2
        // и использовать её для вызова isFactor() через test()
        ip = myNum2::isFactor;
        result = ip.test(3);
        if (!result) System.out.println("3 не является делителем " + myNum2.getNum());
    }

    //Глава 14, задание: Демонстрация использования ссылки на метод любого экземпляра
    static void methodRefDemo3() {
        boolean result;

        MyIntNum myNum = new MyIntNum(12);
        MyIntNum myNum2 = new MyIntNum(16);

        // Создать ссылку на метод экземпляра isFactor()
        MyIntNumPredicate inp = MyIntNum::isFactor;

        // Вызвать isFactor() на myNum
        result = inp.test(myNum, 3);
        if (result)
            System.out.println("3 является делителем " + myNum.getNum());

        // Вызвать isFactor() на myNum2
        result = inp.test(myNum2, 3);
        if (!result)
            System.out.println("3 не является делителем " + myNum2.getNum());
    }

    //Глава 14, задание: Демонстрация использования ссылки на конструктор
    static void constructorRefDemo() {
        // Создать ссылку на конструктор MyClass.
        // Поскольку метод func() в MyClassFunc принимает аргумент,
        // new ссылается на параметризованный конструктор MyClass,
        // а не на стандартный
        MyClassFunc myClassCons = MyClass::new;

        // Создать экземпляр MyClass через эту ссылку на конструктор
        MyClass mc = myClassCons.func("Тестирование");

        // Использовать только что созданный экземпляр MyClass
        System.out.println("Строка str в mc: " + mc.getStr());
    }

    //Глава 14, задание: Демонстрация использования встроенного функционального
    // интерфейса Predicate
    static void usePredicateInterface() {
        // Это лямбда-выражение использует Predicate<Integer>
        // для выяснения, является ли число чётным
        Predicate<Integer> isEven = (n) -> (n % 2) == 0;

        if (isEven.test(4)) System.out.println("4 - чётное число");
        if (!isEven.test(5)) System.out.println("5 - нечётное число");
    }
}
