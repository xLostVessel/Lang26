//Гончаров В.В. 3.008.2.24
//Глава 9, задание: Упражнение 9.1. Исключение пустой очереди
public class QueueEmptyException extends Exception {
    public String toString() {
        return "\nОчередь пуста.";
    }
}
