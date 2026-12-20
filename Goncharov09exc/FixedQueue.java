//Гончаров В.В. 3.008.2.24
//Глава 9, задание: Упражнение 9.1. Очередь фиксированного размера с исключениями
public class FixedQueue implements ICharQ {
    private char[] q;          // массив для хранения элементов очереди
    private int putloc, getloc; // индексы вставки и извлечения элементов

    // Конструктор пустой очереди заданного размера
    public FixedQueue(int size) {
        q = new char[size];
        putloc = getloc = 0;
    }

    // Поместить символ в очередь
    public void put(char ch) throws QueueFullException {
        if (putloc == q.length)
            throw new QueueFullException(q.length);
        q[putloc++] = ch;
    }

    // Извлечь символ из очереди
    public char get() throws QueueEmptyException {
        if (getloc == putloc)
            throw new QueueEmptyException();
        return q[getloc++];
    }
}
