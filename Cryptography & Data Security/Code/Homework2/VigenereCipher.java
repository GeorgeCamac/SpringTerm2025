public class VigenereCipher {
    private String text;
    private String key;
    private String encryptedText;
    public VigenereCipher(String input, String key){
        this.text = input.toLowerCase();
        this.key = key.toLowerCase();
    }

    public String encrypt() {
        StringBuilder encryptedText = new StringBuilder();
        int keyIndex = 0;
        int keyLength = key.length();

        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                char newLetter = (char) (((c - 'a') + (key.charAt(keyIndex) - 'a')) % 26 + 'a');
                encryptedText.append(newLetter);
                keyIndex = (keyIndex + 1) % keyLength;
            } 
        }
        this.encryptedText = encryptedText.toString();
        return encryptedText.toString();
    }

    public String decrypt() {
        StringBuilder decryptedText = new StringBuilder();
        int keyIndex = 0;
        int keyLength = key.length();

        for (char c : encryptedText.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                char newLetter = (char) (((c - 'a') - (key.charAt(keyIndex) - 'a')+26) % 26 + 'a');
                decryptedText.append(newLetter);
                keyIndex = (keyIndex + 1) % keyLength;
            } 
        }

        return decryptedText.toString();
    }
    
  
    public static void main(String[] args) {
        VigenereCipher cipher = new VigenereCipher("Hellenism was the combination of Greek, Persian, and Egyptian cultures. During this remarkable time period, people were encouraged to pursue a formal education and produce many different kinds of art. New forms of math, science, and design made a great impact on society.","battery");
    
        String encrypted = cipher.encrypt();
        System.out.println("Encrypted: " + encrypted);
    
        String decrypted = cipher.decrypt();
        System.out.println("Decrypted: " + decrypted);
    }
    
    

}
