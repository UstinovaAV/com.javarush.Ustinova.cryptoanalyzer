import java.util.HashMap;
import java.util.Map;

public class BruteForce {

    // Алфавит
    private static final char[] ALPHABET = {
            'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'и', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'я', '.', ',', '«', '»', '"', '\'', ':', '!', '?', ' '
    };

    // Map для поиска индексов символов в алфавите
    private static final Map<Character, Integer> ALPHABET_INDEX_MAP = new HashMap<>();

    static {
        for (int i = 0; i < ALPHABET.length; i++) {
            ALPHABET_INDEX_MAP.put(ALPHABET[i], i);
        }
    }


    public String decryptByBruteForce(String encryptedText) {
        StringBuilder allDecryptedVariants = new StringBuilder();

        // перебор всех сдвигов
        for (int shift = 1; shift < ALPHABET.length; shift++) {
            String decryptedText = transformText(encryptedText, -shift);

            // вывод в формате Сдвиг + счётчик и на новой строчке сам текст
            allDecryptedVariants.append("Сдвиг: ").append(shift).append("\n");
            allDecryptedVariants.append(decryptedText).append("\n\n");
        }

        return allDecryptedVariants.toString();
    }

    // сам метод дешифровки теста
    private String transformText(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            Integer index = ALPHABET_INDEX_MAP.get(c);

            if (index != null) {
                int newIndex = (index + shift + ALPHABET.length) % ALPHABET.length;
                result.append(ALPHABET[newIndex]);
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}