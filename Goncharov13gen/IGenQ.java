//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Упражнение 13.1. Обобщённый интерфейс очереди
public interface IGenQ<T> {
    // Поместить элемент в очередь
    void put(T ch) throws QueueFullException;

    // Извлечь элемент из очереди
    T get() throws QueueEmptyException;
}
