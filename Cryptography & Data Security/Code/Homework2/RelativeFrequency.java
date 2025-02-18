import java.text.DecimalFormat;

public class RelativeFrequency{
    private String text;
    private int[] letters = new int[26];
    public RelativeFrequency(String inputText){
        text = inputText.toLowerCase();
    }
    public void findFrequency(){
        DecimalFormat df = new DecimalFormat("0.00");
        int[] letters = new int[26];
        for (char x : text.toCharArray()){
            if(x >= 'a' && x <= 'z')
            letters[x - 'a'] = (letters[x - 'a'] + 1);
        }
        for(int i = 0; i < letters.length; i++){
            String percent = df.format(((double)letters[i]/(double)text.length()) * 100);
            System.out.println((char)(i + 'a') + ": " + percent + "%");
        }
        this.letters = letters;
    }

    public int findMostFrequent(){
        int mostFrequent = 0;
        for(int i = 0; i < letters.length; i++){
            double percent = (double)letters[i]/(double)text.length(); 
            double percentMostFrequent = (double)letters[mostFrequent]/(double)text.length();
            if (percent > percentMostFrequent){
                mostFrequent = i;
            }
        }
        return mostFrequent;
    }

    public static void main(String[] args) {
        RelativeFrequency test = new RelativeFrequency("abcdefghijklmnopqrstuvwxyzeeeeeeeeeeeeeeeeeeeeeeeeeeesadadefqewgfqerrgvqergvqefqwfseeeeeeeeeeeeeeqweqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqqeeeeeeeeeeeeeee");
        test.findFrequency();

    }
}