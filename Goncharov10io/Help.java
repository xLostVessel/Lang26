//Гончаров В.В. 3.008.2.24
//Глава 10, задание: Упражнение 10.2. Справочная система, использующая диск
import java.io.*;

public class Help {
    String helpfile; // имя справочного файла

    Help(String fname) {
        helpfile = fname;
    }

    // Отображение справочной информации по заданной теме
    boolean helpOn(String what) {
        int ch;
        String topic, info;

        // Открыть справочный файл
        try (BufferedReader helpRdr = new BufferedReader(new FileReader(helpfile))) {
            do {
                // Читать символы, пока не встретится #
                ch = helpRdr.read();

                // Проверить, соответствует ли тема
                if (ch == '#') {
                    topic = helpRdr.readLine();
                    if (what.compareTo(topic) == 0) { // Тема найдена
                        do {
                            info = helpRdr.readLine();
                            if (info != null) System.out.println(info);
                        } while ((info != null) && (info.compareTo("") != 0));
                        return true;
                    }
                }
            } while (ch != -1);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при попытке доступа к справочному файлу.");
            return false;
        }
        return false; // Тема не найдена
    }

    // Получение справочной темы
    String getSelection() {
        String topic = "";
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Укажите тему: ");
        try {
            topic = br.readLine();
        }
        catch (IOException exc) {
            System.out.println("Ошибка при чтении с консоли.");
        }
        return topic;
    }
}
