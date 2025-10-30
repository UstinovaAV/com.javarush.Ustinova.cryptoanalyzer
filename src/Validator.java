import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
/*
Валидатор делает две вещи:
1. Проверяет существует ли текстовый файл, из которого нужно прочитать информацию. Если файл не существует, делает подсказку о директории проекта, где файл должен лежать (если указан относительный путь к файлу, а не абсолютный)
2. Проверяет ключ на валидность
*/
public class Validator {

    //метод, который проверяет существование файла. Возвращает false, если файл не существует.
    public boolean fileExists(String filePath) {
        Path path = Paths.get(filePath);
        return Files.exists(path);
    }

    // метод, который выполняет валидацию файла и выбрасывает Exception, если файл не найден.
    // Этот метод будет вызываться в FileManager
    // Если файл не существует, то validateFile выдаст исключение, и работа программы остановится
    // Если файл существует: validateFile завершается без ошибок, и в FileManager сработает следующая инструкция: Path path = Paths.get(filePath)
    public void validateFile(String filePath) throws IOException{
        if (!fileExists(filePath)) {
            throw new IOException("File " + filePath + " not found. \n Если не указан абсолютный путь к файлу для чтения, то он должен находиться в рабочей директории: " + System.getProperty("user.dir"));
        }
    }

}

