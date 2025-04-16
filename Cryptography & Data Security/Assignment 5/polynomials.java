public class polynomials {
    public int[] statement1;
    public int[] statement2;
    static final int[] irreducible = {1, 0, 0, 1, 1}; 

    
    public polynomials(int[] statement1, int[] statement2) {
        this.statement1 = statement1;
        this.statement2 = statement2;
    }

    
    public int[] addPolynomials() {
        int maxLen = Math.max(statement1.length, statement2.length);
        int[] result = new int[maxLen];
        int minLen = Math.min(statement1.length, statement2.length);
        for (int i = 0; i < minLen; i++) {
            result[i] = statement1[i] ^ statement2[i];
        }
        if (statement1.length > statement2.length) {
            for (int i = minLen; i < maxLen; i++) {
                result[i] = statement1[i];
            }
        } else {
            for (int i = minLen; i < maxLen; i++) {
                result[i] = statement2[i];
            }
        }
        return result;
    }
    

    
    public int[] multiplyPolynomials() {
        int[] result = new int[statement1.length + statement2.length - 1];

        for (int i = 0; i < statement1.length; i++) {
            for (int j = 0; j < statement2.length; j++) {
                result[i + j] ^= statement1[i] * statement2[j]; 
            }
        }
        return modReduce(result, irreducible);
    }

    
    public int[] modReduce(int[] polynomial, int[] mod) {
        while (polynomial.length >= mod.length) {
            if (polynomial[polynomial.length - 1] == 1) {
                for (int i = 0; i < mod.length; i++) {
                    polynomial[polynomial.length - 1 - i] ^= mod[mod.length - 1 - i];
                }
            }
            polynomial = trimLeadingZeros(polynomial);
        }
        return polynomial;
    }

    
    public int[] trimLeadingZeros(int[] poly) {
        int last = poly.length - 1;
        while (last > 0 && poly[last] == 0) last--;

        int[] trimmed = new int[last + 1];
        System.arraycopy(poly, 0, trimmed, 0, trimmed.length);
        return trimmed;
    }
    
    public static String toPolynomialString(int[] poly) {
        StringBuilder sb = new StringBuilder();
        for (int i = poly.length - 1; i >= 0; i--) {
            if (poly[i] == 1) {
                if (sb.length() > 0) sb.append(" + ");
                if (i == 0) sb.append("1");
                else if (i == 1) sb.append("x");
                else sb.append("x^").append(i);
            }
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }


    public static void main(String[] args) {
        int[] A1 = {1, 0, 1};          // x^2 + 1       //use twice
        int[] B1 = {1, 0, 1, 1};       // x^3 + x^2 + 1
        int[] B2 = {1, 1};             // x + 1

        polynomials test1 = new polynomials(A1, B1);
        polynomials test2 = new polynomials(A1, B2);

        int[] add1 = test1.addPolynomials();
        int[] mul1 = test1.multiplyPolynomials();
        int[] add2 = test2.addPolynomials();
        int[] mul2 = test2.multiplyPolynomials();

        System.out.println("A(x) = " + toPolynomialString(A1));
        System.out.println("B1(x) = " + toPolynomialString(B1));
        System.out.println("A(x) + B1(x) = " + toPolynomialString(add1));
        System.out.println("A(x) * B1(x) mod P(x) = " + toPolynomialString(mul1));
        System.out.println();
        System.out.println("(x) = " + toPolynomialString(A1));
        System.out.println("B2(x) = " + toPolynomialString(B2));
        System.out.println("A(x) + B2(x) = " + toPolynomialString(add2));
        System.out.println("A(x) * B2(x) mod P(x) = " + toPolynomialString(mul2));
    }
}
