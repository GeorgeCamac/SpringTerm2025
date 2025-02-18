public class AffineCipher {
    private String text;
    private String encryptedText;
    private final int a = 5;  // 'a' must be coprime with 26
    private final int b = 8;  // 'b' is the shift constant

    public AffineCipher(String text) {
        this.text = text.toLowerCase();
    }

    // Encrypts the text using the formula: E(x) = (a * x + b) % 26
    public String encrypt() {
        StringBuilder output = new StringBuilder();
        for (char x : text.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                int newValue = ((a * (x - 'a') + b) % 26) + 'a';
                output.append((char) newValue);
            } else {
                output.append(x);
            }
        }
        encryptedText = output.toString();
        return encryptedText;
    }

    // Decrypts the text using the formula: D(y) = a_inv * (y - b) % 26
    public String decrypt() {
        StringBuilder output = new StringBuilder();
        int aInverse = modInverse(a, 26);  // Modular inverse of 'a'

        for (char x : encryptedText.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                int newValue = (aInverse * ((x - 'a' - b + 26) % 26)) % 26 + 'a';
                output.append((char) newValue);
            } else {
                output.append(x);
            }
        }
        return output.toString();
    }

    // Calculates the modular inverse of 'a' modulo 26
    public int modInverse(int a, int m) {
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) {
                return x;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        String plainText = "helloaffinecipher";
        AffineCipher affineCipher = new AffineCipher(plainText);

        String encrypted = affineCipher.encrypt();
        System.out.println("Encrypted: " + encrypted);

        String decrypted = affineCipher.decrypt();
        System.out.println("Decrypted: " + decrypted);
    }
}
