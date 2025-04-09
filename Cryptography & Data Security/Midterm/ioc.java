public class ioc {
    public static double calculateIC(String text) {
        text = text.replaceAll("[^A-Za-z]", "").toUpperCase();
        int[] letters = new int[26];
        for (char c : text.toCharArray()) {
            letters[c - 'A']++;
        }

        int N = text.length();
        if (N <= 1) return 0.0;
        double ioc = 0.0;
        
        for (int freq : letters) {
            ioc += freq * (freq - 1);
        }

        return ioc / (N * (N - 1));
    }

    public static void main(String[] args) {
        String input = "VVQGYTVVVKALURWFHQACMMVLEHUCATWFHHIPLXHVUWSCIGINCMUHNHQRMSUIMH WZODXTNAEKVVQGYTVVQPHXINWCABASYYMTKSZRCXWRPRFWYHXYGFIPSBWKQAMZ YBXJQQABJEMTCHQSNAEKVVQGYTVVPCAQPBSLURQUCVMVPQUTMMLVHWDHNFIKJC PXMYEIOCDTXBJWKQGAN";
        double ic = calculateIC(input);
        System.out.printf("Index of Coincidence: %.6f\n", ic);
    }
}
