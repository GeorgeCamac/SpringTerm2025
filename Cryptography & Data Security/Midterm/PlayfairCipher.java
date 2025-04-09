import java.util.Scanner;

public class PlayfairCipher {
    private char[][] keyMatrix = new char[5][5];
    private int[] rowPos = new int[26];
    private int[] colPos = new int[26];

    public String encrypt(String plaintext) {
        String newText = regroupText(plaintext);
        System.out.println("Regrouped Text: " + newText);
        StringBuilder cipherText = new StringBuilder();
        for (int i = 0; i < newText.length(); i += 2) {
            char a = newText.charAt(i);
            char b = newText.charAt(i + 1);
            int rowA = rowPos[a - 'A'];
            int colA = colPos[a - 'A'];
            int rowB = rowPos[b - 'A'];
            int colB = colPos[b - 'A'];
            if (rowA == rowB) {
                colA = (colA + 1) % 5;
                colB = (colB + 1) % 5;
            } else if (colA == colB) {
                rowA = (rowA + 1) % 5;
                rowB = (rowB + 1) % 5;
            } else {
                int temp = colA;
                colA = colB;
                colB = temp;
            }
            cipherText.append(keyMatrix[rowA][colA]);
            cipherText.append(keyMatrix[rowB][colB]);
        }
        return cipherText.toString();
    }

    public void createKeyMatrix(String key) {
        boolean[] used = new boolean[26];  
        String upperKey = key.toUpperCase().replaceAll("[^A-Z]", "");  
        int matrixIndex = 0;

        for (char c : upperKey.toCharArray()) {
            if (c == 'J') c = 'I';  
            int index = c - 'A';
            if (!used[index]) {
                used[index] = true;
                if (c == 'I') used['J' - 'A'] = true;
                keyMatrix[matrixIndex / 5][matrixIndex % 5] = c;
                rowPos[index] = matrixIndex / 5;
                colPos[index] = matrixIndex % 5;
                matrixIndex++;
            }
        }

        for (char ch = 'A'; ch <= 'Z'; ch++) {
            if (ch == 'J') continue;
            int index = ch - 'A';
            if (!used[index]) {
                used[index] = true;
                keyMatrix[matrixIndex / 5][matrixIndex % 5] = ch;
                rowPos[index] = matrixIndex / 5;
                colPos[index] = matrixIndex % 5;
                matrixIndex++;
            }
        }
    }

    public String regroupText(String plaintext) {
        String upperText = plaintext.toUpperCase().replaceAll("[^A-Z]", "");
        upperText = upperText.replace('J', 'I');
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < upperText.length()) {
            char first = upperText.charAt(i);
            char second;
            if (i == upperText.length() - 1) {
                second = 'X';
                result.append(first).append(second);
                i++;
            } else {
                second = upperText.charAt(i + 1);
                if (first == second) {
                    result.append(first).append('X');
                    i++;
                } else {
                    result.append(first).append(second);
                    i += 2;
                }
            }
        }
        if (result.length() % 2 != 0) {
            result.append('X');
        }
        return result.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input your key:");
        String key = scanner.nextLine();
        System.out.println("Input your plaintext:");
        String plaintext = scanner.nextLine();
        PlayfairCipher cipher = new PlayfairCipher();
        cipher.createKeyMatrix(key);
        System.out.println("Plaintext:  " + plaintext);
        String encrypted = cipher.encrypt(plaintext);
        
        System.out.println("Encrypted:  " + encrypted);
    }
}
