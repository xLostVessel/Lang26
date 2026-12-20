//Гончаров В.В. 3.008.2.24
//Глава 9, задание: Создание подкласса Exception
public class NonIntResultException extends Exception {
    int n;
    int d;

    NonIntResultException(int i, int j) {
        n = i;
        d = j;
    }

    public String toString() {
        return "Результат операции " + n + " / " + d + " не является целым числом.";
    }
}
