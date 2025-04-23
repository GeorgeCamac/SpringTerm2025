public class AffineCipher {
    private String text;
    private String encryptedText;
    private final int a = 5;  
    private final int b = 7;  

    public AffineCipher(String text) {
        this.text = text.toLowerCase();
    }

    public String encrypt() {
        StringBuilder output = new StringBuilder();
        for (char x : text.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                int newValue = ((a * (x - 'a') + b) % 26) + 'a';
                output.append((char) newValue);
            } 
        }
        encryptedText = output.toString();
        return encryptedText;
    }

    public String decrypt() {
        StringBuilder output = new StringBuilder();
        int aInverse = modInverse(a, 26); 

        for (char x : text.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                int newValue = (aInverse * ((x - 'a' - b + 26) % 26)) % 26 + 'a';
                output.append((char) newValue);
            } else {
                output.append(x);
            }
        }
        return output.toString();
    }

    public int modInverse(int a, int m) {
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) {
                return x;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        String plainText = "yqbrzkzozghuvphktvtmxuzpbhuthphyybozgrqhurbvywbebuwtzuphuxrzutvwbohyvzutmdyvuyqbphazovyxzgrhtbtybuwtyzeozybryyqbhuvphkgozpwhulbomxobuwbovulvykbttrzutevrdzdteboqhetvyphxmbthvwyqhyvgrzkzovulvtphvukxeozybryvibyqbobzdlqyyzmbmdygbnmovlqykxrzkzobwhuvphktyqbobhobqznbibouzyhgbnrhtbtvunqvrqivivwrzkzothobyqbptbkibteozybryvibyqbfvulgvtqbovytbkgyqzdlqtzmovlqykxrzkzobwvtmxuzpbhutbhtxyztbbyqbmkdbqhopzuvcbtnvyqyqbnhybohuwyqbmvowhtvywhoythkzulyqbtyobhpkzzfthkpztykvfbhgkhtqzgtdukvlqy";
        AffineCipher affineCipher = new AffineCipher(plainText);

       // String encrypted = affineCipher.encrypt();
        //System.out.println("Encrypted: " + encrypted);

        String decrypted = affineCipher.decrypt();
        System.out.println("Decrypted: " + decrypted);
    }
}
