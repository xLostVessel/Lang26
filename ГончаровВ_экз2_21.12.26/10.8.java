import java.io.*;

// Копирует текстовый файл, заменяя пробелы дефисами.
// Символьные потоки + try с ресурсами.
// Запуск: java CopyHyphen исходный.txt результат.txt
class CopyHyphen {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: java CopyHyphen откуда куда");
            return;
        }

        try (FileReader fr = new FileReader(args[0]);
             FileWriter fw = new FileWriter(args[1])) {
            int ch;
            while ((ch = fr.read()) != -1) {
                if ((char) ch == ' ')
                    ch = '-';
                fw.write(ch);
            }
        } catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }
        // fr и fw закрываются автоматически
    }
}
