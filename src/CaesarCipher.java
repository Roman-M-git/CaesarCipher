public class CaesarCipher {
    private static final char[] ALPHABET = {
            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
            'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
            '.', ',', '"', '"', ':', '!', '?', ' '
    };

    public static String encrypt(String text, int key) {
        return shiftText(text, key);
    }

    public static String decrypt(String text, int key) {
        return shiftText(text, -key);
    }

    private static String shiftText(String text, int key) {
        StringBuilder result = new StringBuilder();
        int len = ALPHABET.length;

        for (char ch : text.toLowerCase().toCharArray()) {
            int index = indexOf(ch);
            if (index != -1) {
                int newIndex = (index + key + len) % len;
                result.append(ALPHABET[newIndex]);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    private static int indexOf(char ch) {
        for (int i = 0; i < ALPHABET.length; i++) {
            if (ALPHABET[i] == ch) return i;
        }
        return -1;
    }
}
