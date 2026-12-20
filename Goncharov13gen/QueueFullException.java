//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Упражнение 13.1. Исключение переполненной очереди
public class QueueFullException extends Exception {
    int size;

    QueueFullException(int s) {
        size = s;
    }

    public String toString() {
        return "\nОчередь заполнена. Максимальный размер очереди: " + size;
    }
}
