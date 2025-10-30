import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;


public class FileManager {

    private final Validator validator;

    public FileManager() {
        this.validator = new Validator();
    }

    public String readFile(String filePath) throws IOException {
        // Валидация существования файла
        validator.validateFile(filePath);

        // Если валидация прошла успешно, то получаем файл
        Path path = Paths.get(filePath);

        // Чтение всего файла в строку с указанием кодировки UTF-8
        return Files.readString(path, StandardCharsets.UTF_8);
    }


    public void writeFile(String content, String filePath) throws IOException {
        Path path = Paths.get(filePath);
        // Запись строки в файл с указанием кодировки UTF-8
        Files.writeString(path, content, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
    }

}