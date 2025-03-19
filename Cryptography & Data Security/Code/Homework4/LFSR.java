package Homework4;
import java.util.Random;
import java.util.Scanner;

public class LFSR {
    //list of variables for determining the LFSR values
    private int[] register;  
    private int[] taps;      
    private int degree;     

    // The Constructor will initialize the LFSR taking parameters
    public LFSR(int degree, int[] taps) {
        this.degree = degree;
        this.taps = taps;
        this.register = new int[degree];

        // Initialize register randomly
        Random rnd = new Random();
        for (int i = 0; i < degree; i++) {
            register[i] = rnd.nextInt(2); // 0 or 1
        }
    }
    // Method to generate the next bit in the key stream
    public int generate() {
        int firstBit = 0;
        // we loop through the taps and XOR the tapped positions
        for (int tap : taps) {
            firstBit ^= register[tap - 1]; // Convert 1-based to 0-based index
        }
        // Shift the register to the right
        for (int i = degree - 1; i > 0; i--) {
            register[i] = register[i - 1];
        }
        // Insert the firstback bit at the first position
        register[0] = firstBit;

        return register[degree - 1]; // output bit 
    }

    // generates the keystream up to i bits
    public void generateKeyStream(int numBits) {
        System.out.print("Key Stream: ");
        for (int i = 0; i < numBits; i++) {
            System.out.print(generate());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get LFSR degree from user
        System.out.print("Enter the degree: ");
        int degree = scanner.nextInt();

        // Get tap positions
        System.out.print("Enter number of taps: ");
        int numTaps = scanner.nextInt();
        int[] taps = new int[numTaps];

        System.out.println("Enter " + numTaps + " tap positions: ");
        for (int i = 0; i < numTaps; i++) {
            taps[i] = scanner.nextInt();
        }

        // Get number of bits to generate
        System.out.print("Enter number of key stream bits to generate: ");
        int numBits = scanner.nextInt();

        // Create LFSR instance with random initial state
        LFSR lfsr = new LFSR(degree, taps);

        // Generate and print the key stream
        lfsr.generateKeyStream(numBits);

        scanner.close();
    }
}
