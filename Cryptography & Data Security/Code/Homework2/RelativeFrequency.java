import java.text.DecimalFormat;

public class RelativeFrequency {
    private String text;
    private int[] letters = new int[26];

    public RelativeFrequency(String inputText) {
        text = inputText.toLowerCase();
    }

    public void findFrequency() {
        DecimalFormat df = new DecimalFormat("0.00");
        for (char x : text.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                letters[x - 'a']++;
            }
        }
        for (int i = 0; i < letters.length; i++) {
            String percent = df.format(((double) letters[i] / (double) text.length()) * 100);
            System.out.println((char) (i + 'a') + ": " + percent + "%");
        }
    }

    public int findMostFrequent() {
        int mostFrequent = 0;
        for (int i = 1; i < letters.length; i++) {
            if (letters[i] > letters[mostFrequent]) {
                mostFrequent = i;
            }
        }
        return mostFrequent;
    }

    public int findCipherValue() {
        int mostFrequent = this.findMostFrequent();
        int assumedE = 'e' - 'a'; 
        int cipherValue = (mostFrequent - assumedE + 26) % 26;
        return cipherValue;
    }

    public String decrypt() {
        int cipherValue = this.findCipherValue();
        StringBuilder output = new StringBuilder();
        
        for (char x : text.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                int newValue = (x - 'a' - cipherValue + 26) % 26 + 'a';
                output.append((char) newValue);
            } else {
                output.append(x);
            }
        }
        return output.toString();
    }

    public static void main(String[] args) {
        String cipherText = "gyznkjgeycktzheznkkburazoutulroqkotzurubkcgygiikrkxgzkjcnozklgtmnosykrlhkmgtzumxucgcgxkulozznuamnotnoyiutyiouaytkyynkqtkctuzcngzrubkcgyozsgtolkyzkjozykrlzunosgygbuojotnoyhkotmgnatmxeginotmekgxtotmbuojzngzirgsuaxkjzuhklorrkjozcgygvgotgtjgtatxkyzgtjozxkikobkjkgyksktzutreheznkzuainulznktkcmujoyvxkyktikgzyainzoskyrubkcgypuezunosgcorjqkktznxorrotmygzoylgizouthazcnktgcgelxusnoymujznkvgotgtjznkatxkyzxkzaxtkjznkbuojotnosyvxgtmavgtjvxkyykjgmgotyznoscoznozyksvzotkyygtjznknatmkxmtgckjgtjmtgckjatikgyotmre"; 
        RelativeFrequency test = new RelativeFrequency(cipherText);
        test.findFrequency();
        int shiftKey = test.findCipherValue();
        System.out.println("Shift Key: " + shiftKey);
        String decryptedMessage = test.decrypt();
        System.out.println("Decrypted: " + decryptedMessage);
    }
}
