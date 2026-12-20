//Гончаров В.В. 3.008.2.24
//Глава 14, задание: Ссылка на статический метод
class MyIntPredicates {
    // Статический метод, который возвращает true, если число простое
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if ((n % i) == 0)
                return false;
        }
        return true;
    }

    // Статический метод, который возвращает true, если число чётное
    static boolean isEven(int n) {
        return (n % 2) == 0;
    }

    // Статический метод, который возвращает true, если число положительное
    static boolean isPositive(int n) {
        return n > 0;
    }
}
