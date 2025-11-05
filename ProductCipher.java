import java.util.*;

public class ProductCipher {

    public static String substitutionEncrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char) ((c - base + key) % 26 + base);
            }
            result.append(c);
        }
        return result.toString();
    }

    public static String substitutionDecrypt(String text, int key) {
        return substitutionEncrypt(text, 26 - key);
    }

    public static String transpositionEncrypt(String text, String key) {
        int col = key.length();
        int row = (int) Math.ceil((double) text.length() / col);
        char[][] matrix = new char[row][col];

        int k = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (k < text.length())
                    matrix[i][j] = text.charAt(k++);
                else
                    matrix[i][j] = 'X';
            }
        }

        Integer[] order = getKeyOrder(key);

        StringBuilder cipher = new StringBuilder();
        for (int idx : order) {
            for (int i = 0; i < row; i++) {
                cipher.append(matrix[i][idx]);
            }
        }

        return cipher.toString();
    }

    public static String transpositionDecrypt(String text, String key) {
        int col = key.length();
        int row = (int) Math.ceil((double) text.length() / col);
        char[][] matrix = new char[row][col];

        Integer[] order = getKeyOrder(key);

        int k = 0;
        for (int idx : order) {
            for (int i = 0; i < row; i++) {
                matrix[i][idx] = text.charAt(k++);
            }
        }

        StringBuilder plain = new StringBuilder();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                plain.append(matrix[i][j]);
            }
        }

        return plain.toString().replaceAll("X+$", ""); // remove padding
    }

    private static Integer[] getKeyOrder(String key) {
        Character[] keyChars = new Character[key.length()];
        for (int i = 0; i < key.length(); i++) keyChars[i] = key.charAt(i);

        Integer[] order = new Integer[key.length()];
        for (int i = 0; i < key.length(); i++) order[i] = i;

        Arrays.sort(order, Comparator.comparingInt(i -> keyChars[i]));
        return order;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext: ");
        String plaintext = sc.nextLine();

        System.out.print("Enter numeric key for substitution: ");
        int subKey = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter string key for transposition: ");
        String transKey = sc.nextLine().toUpperCase();

        String afterSub = substitutionEncrypt(plaintext.toUpperCase(), subKey);
        String cipherText = transpositionEncrypt(afterSub, transKey);
        System.out.println("\nEncrypted Text: " + cipherText);

        String afterTransDecrypt = transpositionDecrypt(cipherText, transKey);
        String decryptedText = substitutionDecrypt(afterTransDecrypt, subKey);
        System.out.println("Decrypted Text: " + decryptedText);
    }
}
