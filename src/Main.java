import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Программа для работы с шифром Цезаря.");
        System.out.println("------------------------------------");
        System.out.println("Выберите режим работы:");
        System.out.println("1. Зашифровать файл методом Цезаря");
        System.out.println("2. Расшифровать зашифрованный файл с указанием ключа");
        System.out.println("3. Расшифровать файл методом BruteForce (перебор всех ключей)");
        System.out.println("------------------------------------");

        int userChoice = chooseMode(); // Выбор режима работы
        String inputFilePath = "";
        String outputFilePath = "";
        int shift = 0;

        switch (userChoice) {
            case 1:
                System.out.println("Режим: Шифрование файла.");
                inputFilePath = chooseFile("Введите путь к файлу для шифрования:");
                outputFilePath = chooseFile("Введите путь для сохранения зашифрованного файла:");
                shift = chooseShift("Введите ключ-сдвиг для шифрования:");
                encryptFile(inputFilePath, outputFilePath, shift);
                break;

            case 2:
                System.out.println("Режим: Дешифрование файла.");
                inputFilePath = chooseFile("Введите путь к зашифрованному файлу:");
                outputFilePath = chooseFile("Введите путь для сохранения расшифрованного файла:");
                shift = chooseShift("Введите ключ-сдвиг для дешифрования:");
                decryptFile(inputFilePath, outputFilePath, shift);
                break;

            case 3:
                System.out.println("Режим: Автоматическая расшифровка файла методом BruteForce.");
                inputFilePath = chooseFile("Введите путь к зашифрованному файлу:");
                outputFilePath = chooseFile("Введите путь для сохранения расшифрованного файла:");
                bruteForceFile(inputFilePath, outputFilePath);
                break;

            default:
                System.out.println("Неопознанная команда!");
        }
    }

    // Метод для выбора режима работы программы.
    public static int chooseMode() {
        Scanner scanner = new Scanner(System.in);
        int userChoice = -1; // Переменная для хранения выбора пользователя. Поскольку метод должен вернуть int, userChoice должен быть числом.
        boolean correctInput = false; // Флаг для проверки корректности ввода. пока он false. как только пользователь введет правильно всё, переменная станет true

        while (!correctInput) { //цикл будет крутиться пока пользователь не введет правильное число
            System.out.print("Введите число (1, 2 или 3): ");
            String userInput = scanner.next();
            try {
                userChoice = Integer.parseInt(userInput); // парсим число из ввода
                if (userChoice >= 1 && userChoice <= 3) { // correctInput будет true только если пользователь ввёл 1,2 или 3
                    correctInput = true;
                } else {
                    System.out.println("Введите число 1, 2 или 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Вы должны ввести число 1, 2 или 3.");
            }
        }
        return userChoice;
    }

    //запроса пути к файлу.

    public static String chooseFile(String prompt) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(prompt + " ");
        return scanner.nextLine();
    }


    //запроса ключа-сдвига
    public static int chooseShift(String prompt) {
        Scanner scanner = new Scanner(System.in);
        int shift = 0;
        boolean correctInput = false;

        while (!correctInput) {
            System.out.print(prompt + " ");
            String userInput = scanner.next();
            try {
                shift = Integer.parseInt(userInput);
                correctInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
        return shift;
    }


    // метод для шифрования текста. тут я вызываю файл менедер и класс Cipher для шифрования файла.
    public static void encryptFile(String inputFilePath, String outputFilePath, int shift) {
        FileManager fileManager = new FileManager();
        Cipher cipher = new Cipher();

        try {
            // получаю исходный файл
            String originalText = fileManager.readFile(inputFilePath);
            System.out.println("Исходный текст:");
            System.out.println(originalText);

            // Шифровка текста
            String encryptedText = cipher.encrypt(originalText, shift);
            System.out.println("Зашифрованный текст:");
            System.out.println(encryptedText);


            fileManager.writeFile(encryptedText, outputFilePath); // запись в файл
            System.out.println("Текст успешно зашифрован и записан в файл: " + outputFilePath); //вывод в консоль

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }

    // метод дешифровки файла.
    public static void decryptFile(String inputFilePath, String outputFilePath, int shift) {
        FileManager fileManager = new FileManager();
        Cipher cipher = new Cipher();

        try {
            // прочитать файл и в консоль напечатать что там
            String encryptedText = fileManager.readFile(inputFilePath);
            System.out.println("Зашифрованный текст:");
            System.out.println(encryptedText);

            // расшифрование. shift должен поменяться на отрицательное цисло
            String decryptedText = cipher.decrypt(encryptedText, shift);
            System.out.println("Расшифрованный текст:");
            System.out.println(decryptedText);

            // запис текста в файл
            fileManager.writeFile(decryptedText, outputFilePath);
            System.out.println("Текст успешно расшифрован и записан в файл: " + outputFilePath);

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }

    // метод, который вызывает класс BruteForct
    public static void bruteForceFile(String inputFilePath, String outputFilePath) {
        FileManager fileManager = new FileManager();
        BruteForce bruteForce = new BruteForce();

        try {
            String encryptedText = fileManager.readFile(inputFilePath);
            System.out.println("Зашифрованный текст:");
            System.out.println(encryptedText);

            // дешифровка
            String decryptedText = bruteForce.decryptByBruteForce(encryptedText);
            System.out.println("Расшифрованный текст:");
            System.out.println(decryptedText);

            // текст в файл в файл
            fileManager.writeFile(decryptedText, outputFilePath);
            System.out.println("Текст успешно расшифрован и записан в файл: " + outputFilePath);

        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }
}