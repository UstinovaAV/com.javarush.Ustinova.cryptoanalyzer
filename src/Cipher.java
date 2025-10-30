import java.util.HashMap;
import java.util.Map;

public class Cipher {

    // Константа для алфавита (массив занимает меньше памяти, чем список)
    //Используется массив ALPHABET для хранения символов. Это более эффективно по памяти, но не факт, что в 15 раз.
    private static final char[] ALPHABET = {
            'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'и', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'я', '.', ',', '«', '»', '"', '\'', ':', '!', '?', ' '
    };

    private static final Map<Character, Integer> ALPHABET_INDEX_MAP = new HashMap();

    static{
        for (int i = 0; i < ALPHABET.length; i++) {
            ALPHABET_INDEX_MAP.put(ALPHABET[i], i);
        }
    }

    //
    public String encrypt(String text, int shift) {
        return transformText(text, shift);
    }

    //
    public String decrypt(String encryptedText, int shift) {
        // Для расшифровки используем отрицательный сдвиг
        return transformText(encryptedText, -shift);
    }

    private String transformText(String text, int shift) {
        StringBuilder result = new StringBuilder();

        // Проходим по каждому символу в тексте
        for (char c : text.toCharArray()) {
            Integer index = ALPHABET_INDEX_MAP.get(c);

            // Если символ найден в алфавите, выполняем сдвиг
            if (index != null) {
                int newIndex = (index + shift + ALPHABET.length) % ALPHABET.length;
                result.append(ALPHABET[newIndex]);
            } else {
                // Если символ не найден в алфавите, оставляем его без изменений
                result.append(c);
            }
        }

        return result.toString();
    }
}