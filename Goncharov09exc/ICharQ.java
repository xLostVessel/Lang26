//Гончаров В.В. 3.008.2.24
//Глава 9, задание: Упражнение 9.1. Интерфейс очереди с исключениями
public interface ICharQ {
    // Поместить символ в очередь
    void put(char ch) throws QueueFullException;

    // Извлечь символ из очереди
    char get() throws QueueEmptyException;
}
