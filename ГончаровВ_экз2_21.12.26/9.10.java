// Исключение: стек полон
class StackFullException extends Exception {
    int size;
    StackFullException(int s) { size = s; }
    public String toString() {
        return "Стек полон. Максимальный размер: " + size;
    }
}

// Исключение: стек пуст
class StackEmptyException extends Exception {
    public String toString() {
        return "Стек пуст.";
    }
}

// Стек символов из главы 6, теперь с исключениями
class Stack {
    private char[] stck;
    private int tos; // вершина стека

    Stack(int size) {
        stck = new char[size];
        tos = 0;
    }

    void push(char ch) throws StackFullException {
        if (tos == stck.length)
            throw new StackFullException(stck.length);
        stck[tos++] = ch;
    }

    char pop() throws StackEmptyException {
        if (tos == 0)
            throw new StackEmptyException();
        return stck[--tos];
    }
}

class StackExcDemo {
    public static void main(String[] args) {
        Stack stk = new Stack(5);
        try {
            for (int i = 0; i < 6; i++) {   // 6 > 5, на последнем push будет исключение
                System.out.println("Push: " + (char) ('A' + i));
                stk.push((char) ('A' + i));
            }
        } catch (StackFullException exc) {
            System.out.println(exc);
        }

        try {
            for (int i = 0; i < 6; i++)     // снимаем больше, чем лежит
                System.out.println("Pop: " + stk.pop());
        } catch (StackEmptyException exc) {
            System.out.println(exc);
        }
    }
}
