//Гончаров В.В. 3.008.2.24
//Глава 9, задание: Примеры обработки исключений (главный класс)
public class Pr9 {
    public static void main(String[] args) {
        System.out.println("Глава 9. Обработка исключений\n");

        excDemo1();
        // excDemo2();
        // notHandled();           // программа завершится аварийно
        // excTypeMismatch();      // программа завершится аварийно
        // excDemo3();
        // excDemo4();
        // excDemo5();
        // nestTrys();
        // throwDemo();
        // rethrowDemo();
        // useThrowableMethods();
        // finallyDemo();
        // throwsDemo();           // ждёт ввода символа с клавиатуры
        // multiCatch();
        // customExceptDemo();
        // qExcDemo();
    }

    //Глава 9, задание: Демонстрация обработки исключений
    static void excDemo1() {
        int[] nums = new int[4];
        try {
            System.out.println("До генерации исключения.");
            // Генерируем исключение выхода индекса за границы массива
            nums[7] = 10;
            System.out.println("Эта строка не будет отображаться");
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            // Перехват исключения
            System.out.println("Выход за границы массива!");
        }
        System.out.println("После оператора catch.");
    }

    //Глава 9, задание: Исключение, сгенерированное в одном методе, перехватывается в другом
    static void excDemo2() {
        try {
            ExcTest.genException();
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            // Перехват исключения
            System.out.println("Выход за границы массива!");
        }
        System.out.println("После оператора catch.");
    }

    //Глава 9, задание: Позволить машине JVM обработать ошибку
    static void notHandled() {
        int[] nums = new int[4];
        System.out.println("До генерации исключения.");
        // Генерируем исключение выхода индекса за границы массива
        nums[7] = 10;
    }

    //Глава 9, задание: Программа работать не будет: тип в catch не совпадает с типом исключения
    static void excTypeMismatch() {
        int[] nums = new int[4];
        try {
            System.out.println("До генерации исключения.");
            nums[7] = 10;
            System.out.println("Эта строка не будет отображаться");
        }
        // Исключение ArrayIndexOutOfBoundsException нельзя перехватить с помощью ArithmeticException
        catch (ArithmeticException exc) {
            System.out.println("Выход за границы массива!");
        }
        System.out.println("После оператора catch.");
    }

    //Глава 9, задание: Изящно обработать ошибку и продолжить работу
    static void excDemo3() {
        int[] numer = {4, 8, 16, 32, 64, 128};
        int[] denom = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < numer.length; i++) {
            try {
                System.out.println(numer[i] + " / " + denom[i] + " равно " + numer[i] / denom[i]);
            }
            catch (ArithmeticException exc) {
                // Перехват исключения
                System.out.println("Попытка деления на ноль!");
            }
        }
    }

    //Глава 9, задание: Использование нескольких операторов catch
    static void excDemo4() {
        // Здесь массив numer длиннее массива denom
        int[] numer = {4, 8, 16, 32, 64, 128, 256, 512};
        int[] denom = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < numer.length; i++) {
            try {
                System.out.println(numer[i] + " / " + denom[i] + " равно " + numer[i] / denom[i]);
            }
            catch (ArithmeticException exc) {
                System.out.println("Попытка деления на ноль!");
            }
            catch (ArrayIndexOutOfBoundsException exc) {
                System.out.println("Соответствующий элемент не найден.");
            }
        }
    }

    //Глава 9, задание: В последовательности операторов catch подклассы должны предшествовать суперклассам
    static void excDemo5() {
        int[] numer = {4, 8, 16, 32, 64, 128, 256, 512};
        int[] denom = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < numer.length; i++) {
            try {
                System.out.println(numer[i] + " / " + denom[i] + " равно " + numer[i] / denom[i]);
            }
            catch (ArrayIndexOutOfBoundsException exc) {
                // Перехват подкласса
                System.out.println("Соответствующий элемент не найден.");
            }
            catch (Throwable exc) {
                // Перехват суперкласса
                System.out.println("Возникло исключение.");
            }
        }
    }

    //Глава 9, задание: Использование вложенного блока try
    static void nestTrys() {
        int[] numer = {4, 8, 16, 32, 64, 128, 256, 512};
        int[] denom = {2, 0, 4, 4, 0, 8};
        try { // Внешний блок try
            for (int i = 0; i < numer.length; i++) {
                try { // Вложенный блок try
                    System.out.println(numer[i] + " / " + denom[i] + " равно " + numer[i] / denom[i]);
                }
                catch (ArithmeticException exc) {
                    System.out.println("Попытка деления на ноль!");
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Соответствующий элемент не найден.");
            System.out.println("Фатальная ошибка - выполнение программы прервано!");
        }
    }

    //Глава 9, задание: Ручная генерация исключения
    static void throwDemo() {
        try {
            System.out.println("До оператора throw.");
            throw new ArithmeticException(); // Генерация исключения
        }
        catch (ArithmeticException exc) {
            System.out.println("Исключение перехвачено.");
        }
        System.out.println("После блока try/catch.");
    }

    //Глава 9, задание: Повторная генерация исключения
    static void rethrowDemo() {
        try {
            Rethrow.genException();
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            // Повторный перехват исключения
            System.out.println("Фатальная ошибка - выполнение программы прервано!");
        }
    }

    //Глава 9, задание: Использование методов класса Throwable
    static void useThrowableMethods() {
        try {
            ExcTest.genException();
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Стандартное сообщение: ");
            System.out.println(exc);
            System.out.println("\nТрассировка стека: ");
            exc.printStackTrace();
        }
        System.out.println("После оператора catch.");
    }

    //Глава 9, задание: Использование finally
    static void finallyDemo() {
        for (int i = 0; i < 3; i++) {
            UseFinally.genException(i);
            System.out.println();
        }
    }

    //Глава 9, задание: Использование throws
    public static char prompt(String str) throws java.io.IOException {
        System.out.print(str + ": ");
        return (char) System.in.read();
    }

    static void throwsDemo() {
        char ch;
        try {
            // Метод prompt() может сгенерировать исключение
            ch = prompt("Введите букву");
        }
        catch (java.io.IOException exc) {
            System.out.println("Произошло исключение ввода-вывода.");
            ch = 'X';
        }
        System.out.println("Вы нажали клавишу " + ch);
    }

    //Глава 9, задание: Использование средства множественного перехвата
    static void multiCatch() {
        int a = 88, b = 0;
        int result;
        char[] chrs = {'A', 'B', 'C'};
        for (int i = 0; i < 2; i++) {
            try {
                if (i == 0)
                    result = a / b;   // генерируется ArithmeticException
                else
                    chrs[5] = 'X';    // генерируется ArrayIndexOutOfBoundsException
            }
            // Следующая конструкция catch перехватывает оба исключения
            catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Перехвачено исключение: " + e);
            }
        }
        System.out.println("После множественного перехвата.");
    }

    //Глава 9, задание: Использование специального исключения
    static void customExceptDemo() {
        // Массив numer содержит несколько нечётных значений
        int[] numer = {4, 8, 15, 32, 64, 127, 256, 512};
        int[] denom = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < numer.length; i++) {
            try {
                if ((numer[i] % 2) != 0)
                    throw new NonIntResultException(numer[i], denom[i]);
                System.out.println(numer[i] + " / " + denom[i] + " равно " + numer[i] / denom[i]);
            }
            catch (ArithmeticException exc) {
                System.out.println("Попытка деления на ноль!");
            }
            catch (ArrayIndexOutOfBoundsException exc) {
                System.out.println("Соответствующий элемент не найден.");
            }
            catch (NonIntResultException exc) {
                System.out.println(exc);
            }
        }
    }

    //Глава 9, задание: Упражнение 9.1. Демонстрация исключений, связанных с очередью
    static void qExcDemo() {
        FixedQueue q = new FixedQueue(10);
        char ch;
        int i;
        try {
            // Переполнение очереди
            for (i = 0; i < 11; i++) {
                System.out.print("Попытка сохранения: " + (char) ('A' + i));
                q.put((char) ('A' + i));
                System.out.println(" - OK");
            }
            System.out.println();
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            // Опустошение очереди
            for (i = 0; i < 11; i++) {
                System.out.print("Получение очередного символа: ");
                ch = q.get();
                System.out.println(ch);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
    }
}
