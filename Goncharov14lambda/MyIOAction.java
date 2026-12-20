//Гончаров В.В. 3.008.2.24
//Глава 14, задание: Генерация исключений в лямбда-выражениях
import java.io.*;

interface MyIOAction {
    boolean ioAction(Reader rdr) throws IOException;
}
