//Гончаров В.В. 3.008.2.24
//Глава 10, задание: Примеры ввода-вывода (главный класс)
import java.io.*;

public class Pr10 {
    public static void main(String[] args) throws IOException {
        System.out.println("Глава 10. Использование ввода-вывода\n");

        // readBytes();                       // ждёт ввода с клавиатуры
        writeDemo();
        // showFile("test.txt");
        // showFileFinally("test.txt");
        // copyFile("test.txt", "test_copy.txt");
        // showFileTryWithRes("test.txt");
        // copyFileTryWithRes("test.txt", "test_copy2.txt");
        // rwData();
        // compFiles("test.txt", "test_copy.txt");  // упражнение 10.1
        // randomAccessDemo();
        // readChars();                       // ждёт ввода, завершение - точка
        // readLines();                       // ждёт ввода, завершение - stop
        // printWriterDemo();
        // ktoD();                            // ждёт ввода, завершение - stop
        // dtoS();
        // avgNums();                         // ждёт ввода чисел
        // fileHelpDemo();                    // упражнение 10.2, ждёт ввода темы
    }

    //Глава 10, задание: Чтение массива байтов с клавиатуры
    static void readBytes() throws IOException {
        byte[] data = new byte[10];
        System.out.println("Введите символы.");
        System.in.read(data);
        System.out.print("Вы ввели: ");
        for (int i = 0; i < data.length; i++)
            System.out.print((char) data[i]);
        System.out.println();
    }

    //Глава 10, задание: Демонстрация использования System.out.write()
    static void writeDemo() {
        int b;
        b = 'X';
        System.out.write(b);
        System.out.write('\n');
        System.out.flush();
    }

    //Глава 10, задание: Отображение текстового файла
    static void showFile(String fileName) {
        int i;
        FileInputStream fin;

        try {
            fin = new FileInputStream(fileName);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Файл не найден");
            return;
        }

        try {
            // Читать байты, пока не встретится конец файла
            do {
                i = fin.read();
                if (i != -1) System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при чтении файла");
        }

        try {
            fin.close();
        }
        catch (IOException exc) {
            System.out.println("Ошибка при закрытии файла");
        }
    }

    //Глава 10, задание: Закрыть файл при выходе из блока try. Использовать конструкцию finally
    static void showFileFinally(String fileName) {
        int i;
        FileInputStream fin = null;

        // Следующий код открывает файл, читает из него символы
        // и в конце закрывает файл в блоке finally
        try {
            fin = new FileInputStream(fileName);
            do {
                i = fin.read();
                if (i != -1) System.out.print((char) i);
            } while (i != -1);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Файл не найден.");
        }
        catch (IOException exc) {
            System.out.println("Произошла ошибка ввода-вывода");
        }
        finally {
            // Закрыть файл во всех случаях
            try {
                if (fin != null) fin.close();
            }
            catch (IOException exc) {
                System.out.println("Ошибка при закрытии файла");
            }
        }
    }

    //Глава 10, задание: Копирование файла
    static void copyFile(String src, String dest) {
        int i;
        FileInputStream fin = null;
        FileOutputStream fout = null;

        // Копировать файл
        try {
            // Попытка открытия файлов
            fin = new FileInputStream(src);
            fout = new FileOutputStream(dest);
            do {
                i = fin.read();
                if (i != -1) fout.write(i);
            } while (i != -1);
            System.out.println("Файл " + src + " скопирован в " + dest);
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
        finally {
            try {
                if (fin != null) fin.close();
            }
            catch (IOException exc) {
                System.out.println("Ошибка при закрытии входного файла");
            }
            try {
                if (fout != null) fout.close();
            }
            catch (IOException exc) {
                System.out.println("Ошибка при закрытии выходного файла");
            }
        }
    }

    //Глава 10, задание: Применение оператора try с ресурсами для открытия файла
    // и последующего автоматического закрытия после выхода из блока try
    static void showFileTryWithRes(String fileName) {
        int i;
        try (FileInputStream fin = new FileInputStream(fileName)) {
            do {
                i = fin.read();
                if (i != -1) System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: Открыть и управлять двумя файлами посредством оператора try с ресурсами
    static void copyFileTryWithRes(String src, String dest) {
        int i;
        try (FileInputStream fin = new FileInputStream(src);
             FileOutputStream fout = new FileOutputStream(dest)) {
            do {
                i = fin.read();
                if (i != -1) fout.write(i);
            } while (i != -1);
            System.out.println("Файл " + src + " скопирован в " + dest);
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: Запись и последующее чтение двоичных данных
    static void rwData() {
        int i = 10;
        double d = 1023.56;
        boolean b = true;

        // Записать ряд значений
        try (DataOutputStream dataOut =
                     new DataOutputStream(new FileOutputStream("testdata"))) {
            System.out.println("Записано: " + i);
            dataOut.writeInt(i);

            System.out.println("Записано: " + d);
            dataOut.writeDouble(d);

            System.out.println("Записано: " + b);
            dataOut.writeBoolean(b);

            System.out.println("Записано: " + 12.2 * 7.4);
            dataOut.writeDouble(12.2 * 7.4);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при записи");
            return;
        }

        System.out.println();

        // Прочитать ранее записанные значения
        try (DataInputStream dataIn =
                     new DataInputStream(new FileInputStream("testdata"))) {
            i = dataIn.readInt();
            System.out.println("Прочитано: " + i);

            d = dataIn.readDouble();
            System.out.println("Прочитано: " + d);

            b = dataIn.readBoolean();
            System.out.println("Прочитано: " + b);

            d = dataIn.readDouble();
            System.out.println("Прочитано: " + d);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при чтении");
        }
    }

    //Глава 10, задание: Упражнение 10.1. Сравнение двух файлов
    static void compFiles(String file1, String file2) {
        int i = 0, j = 0;

        // Сравнить файлы
        try (FileInputStream f1 = new FileInputStream(file1);
             FileInputStream f2 = new FileInputStream(file2)) {
            // Проверить содержимое каждого файла
            do {
                i = f1.read();
                j = f2.read();
                if (i != j) break;
            } while (i != -1 && j != -1);

            if (i != j)
                System.out.println("Содержимое файлов отличается.");
            else
                System.out.println("Содержимое файлов совпадает.");
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: Демонстрация использования файлов с произвольным доступом
    static void randomAccessDemo() {
        double[] data = {19.4, 10.1, 123.54, 33.0, 87.9, 74.25};
        double d;

        // Открыть и использовать файл с произвольным доступом
        try (RandomAccessFile raf = new RandomAccessFile("random.dat", "rw")) {
            // Записать значения в файл
            for (int i = 0; i < data.length; i++) {
                raf.writeDouble(data[i]);
            }

            // Прочитать определённые значения
            raf.seek(0); // найти первое значение типа double
            d = raf.readDouble();
            System.out.println("Первое значение: " + d);

            raf.seek(8); // найти второе значение типа double
            d = raf.readDouble();
            System.out.println("Второе значение: " + d);

            raf.seek(8 * 3); // найти четвёртое значение типа double
            d = raf.readDouble();
            System.out.println("Четвёртое значение: " + d);

            System.out.println();

            // Прочитать каждое второе значение
            System.out.println("Каждое второе значение: ");
            for (int i = 0; i < data.length; i += 2) {
                raf.seek(8 * i); // найти i-е значение типа double
                d = raf.readDouble();
                System.out.print(d + " ");
            }
            System.out.println();
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: Использование BufferedReader для чтения символов с консоли
    static void readChars() throws IOException {
        char c;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Введите символы; окончание ввода - символ точки.");

        // Читать символы
        do {
            c = (char) br.read();
            System.out.println(c);
        } while (c != '.');
    }

    //Глава 10, задание: Чтение строки с применением BufferedReader
    static void readLines() throws IOException {
        // Создать экземпляр BufferedReader с использованием System.in
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;

        System.out.println("Введите строки текста.");
        System.out.println("Признак конца ввода - строка 'stop'.");
        do {
            str = br.readLine();
            System.out.println(str);
        } while (!str.equals("stop"));
    }

    //Глава 10, задание: Демонстрация использования PrintWriter
    static void printWriterDemo() {
        PrintWriter pw = new PrintWriter(System.out, true);
        int i = 10;
        double d = 123.65;

        pw.println("Использование PrintWriter.");
        pw.println(i);
        pw.println(d);
        pw.println(i + " + " + d + " равно " + (i + d));
    }

    //Глава 10, задание: Простая утилита, которая читает строки текста, введённые с клавиатуры,
    // и записывает их на диск. Демонстрирует использование FileWriter
    static void ktoD() {
        String str;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Признак конца ввода - строка 'stop'.");

        try (FileWriter fw = new FileWriter("test_out.txt")) {
            do {
                System.out.print(": ");
                str = br.readLine();
                if (str.compareTo("stop") == 0) break;
                str = str + "\r\n"; // добавить символы перевода строки
                fw.write(str);
            } while (str.compareTo("stop") != 0);
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: Простая утилита, которая читает содержимое текстового файла
    // и отображает его на экране. Демонстрирует использование FileReader
    static void dtoS() {
        String s;
        // Создать и использовать объект FileReader, помещённый в оболочку BufferedReader
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
    }

    //Глава 10, задание: В этой программе вычисляется среднее значение
    // для последовательности чисел, введённых пользователем
    static void avgNums() throws IOException {
        // Создать экземпляр BufferedReader с использованием System.in
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        int n;
        double sum = 0.0;
        double avg, t;

        System.out.print("Сколько чисел будет введено: ");
        str = br.readLine();
        try {
            n = Integer.parseInt(str);
        }
        catch (NumberFormatException exc) {
            System.out.println("Неверный формат");
            n = 0;
        }

        System.out.println("Ввод " + n + " значений.");
        for (int i = 0; i < n; i++) {
            System.out.print(": ");
            str = br.readLine();
            try {
                t = Double.parseDouble(str);
            }
            catch (NumberFormatException exc) {
                System.out.println("Неверный формат");
                t = 0.0;
            }
            sum += t;
        }
        avg = sum / n;
        System.out.println("Среднее значение: " + avg);
    }

    //Глава 10, задание: Упражнение 10.2. Демонстрация работы справочной системы, использующей диск
    static void fileHelpDemo() {
        Help hlpobj = new Help("helpfile.txt");
        String topic;

        System.out.println("Воспользуйтесь справочной системой.\n" +
                "Для выхода из системы введите 'stop'.");
        for (;;) {
            topic = hlpobj.getSelection();
            if (topic.compareTo("stop") == 0) break;
            if (!hlpobj.helpOn(topic))
                System.out.println("Тема не найдена.\n");
        }
    }
}
