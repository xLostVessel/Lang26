import java.util.Arrays;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;


interface Operation {
    double apply(double a, double b);
}

public class FuncDemo {

    static double calculate(double a, double b, Operation op) {
        return op.apply(a, b);
    }

    static int[] transform(int[] arr, IntUnaryOperator f) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = f.applyAsInt(arr[i]);
        }
        return result;
    }

    
    static int count(int[] arr, IntPredicate condition) {
        int c = 0;
        for (int x : arr) {
            if (condition.test(x)) c++;
        }
        return c;
    }

    public static void main(String[] args) {
        double a = 12, b = 4;
        System.out.println("Калькулятор: a = " + a + ", b = " + b);
        System.out.println("Сумма: " + calculate(a, b, (x, y) -> x + y));
        System.out.println("Разность: " + calculate(a, b, (x, y) -> x - y));
        System.out.println("Произведение: " + calculate(a, b, (x, y) -> x * y));
        System.out.println("Частное: " + calculate(a, b, (x, y) -> x / y));
        System.out.println("Максимум: " + calculate(a, b, Math::max));

        int[] nums = {3, -7, 10, 0, 5, -2, 8};
        System.out.println("\nИсходный массив: " + Arrays.toString(nums));
        System.out.println("Квадраты: " + Arrays.toString(transform(nums, x -> x * x)));
        System.out.println("Модули: " + Arrays.toString(transform(nums, Math::abs)));
        System.out.println("Умножить на 10: " + Arrays.toString(transform(nums, x -> x * 10)));

        System.out.println("\nПоложительных: " + count(nums, x -> x > 0));
        System.out.println("Чётных: " + count(nums, x -> x % 2 == 0));
        System.out.println("Больше 4: " + count(nums, x -> x > 4));
    }
}