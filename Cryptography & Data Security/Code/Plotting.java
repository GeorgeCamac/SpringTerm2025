import java.io.FileWriter;
import java.io.IOException;

public class Plotting {

    public static void plot(int size) {
        int[][] grid = new int[size][size];

   
        for (int i = 0; i < size; i++) { 
            for (int j = 0; j < size; j++) {
                grid[i][j] = (i * j) % size;
            }
        }

  
        String fileName = "Modulo" + size + "Grid.csv";
        try (FileWriter writer = new FileWriter(fileName)) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    writer.append(String.valueOf(grid[i][j]));
                    if (j < size - 1) {
                        writer.append(","); 
                    }
                }
                writer.append("\n"); 
            }
            System.out.println("Grid has been written to " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        plot(21);
    }
}
