//Гончаров В.В. 3.008.2.24
//Глава 13, задание: Упражнение 13.1. Обобщённая очередь
public class GenQueue<T> implements IGenQ<T> {
    private T[] q;              // массив для хранения элементов очереди
    private int putloc, getloc; // индексы вставки и извлечения элементов

    // Конструктор пустой очереди из заданного массива
    public GenQueue(T[] aRef) {
        q = aRef;
        putloc = getloc = 0;
    }

    // Поместить элемент в очередь
    public void put(T obj) throws QueueFullException {
        if (putloc == q.length)
            throw new QueueFullException(q.length);
        q[putloc++] = obj;
    }

    // Извлечь элемент из очереди
    public T get() throws QueueEmptyException {
        if (getloc == putloc)
            throw new QueueEmptyException();
        return q[getloc++];
    }
}
