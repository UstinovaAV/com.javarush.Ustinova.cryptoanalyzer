import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        try {
            // Создаем экземпляры классов
            Cipher cipher = new Cipher();
            FileManager fileManager = new FileManager();

            // Пути к файлам
            String inputFilePath = "input.txt";
            String outputFilePath = "output.txt";

            // Чтение файла
            String originalText = fileManager.readFile(inputFilePath);

            // Шифрование текста
            String encryptedText = cipher.encrypt(originalText, 3);
            System.out.println("Зашифрованный текст: " + encryptedText);

            // Сохранение зашифрованного текста в файл
            fileManager.writeFile(encryptedText, outputFilePath);
            System.out.println("Зашифрованный текст успешно записан в файл.");

            String encryptedTextFromFile = fileManager.readFile(outputFilePath);
            String decryptedText = cipher.decrypt(encryptedTextFromFile, 3);
            System.out.println(decryptedText);
            fileManager.writeFile(decryptedText,
                    "decrypted.txt");


        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }

    }
}