//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Упражнение 13.1. Исключение пустой очереди
public class QueueEmptyException extends Exception {
    public String toString() {
        return "\nОчередь пуста.";
    }
}
