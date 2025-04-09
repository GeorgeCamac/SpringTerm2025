import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class sudoku{
    private int puzzle[][]; // the puzzle matrix
    private int puzzleSize = 9;     // puzzle dimensions

    public sudoku(int puzzle[][]){
        this.puzzle = puzzle;
    }
    // this recursively will try to solve the puzzle by checking where in the puzzle it has a 0 then checking the viable number for that position by calling checkNum
    public boolean solvePuzzle(){
        for(int row = 0; row < puzzleSize; row++){
            for (int column = 0; column < puzzleSize; column++){
                
                if(puzzle[row][column] == 0){
                    for(int i = 1; i <= puzzleSize; i++){
                        
                        if (checkNum(row, column, i)){
                            puzzle[row][column] = i;

                            if(solvePuzzle())
                                return true;

                            puzzle[row][column] = 0;

                        }
                    }
                    return false;
                }
            }
        }
        return true;
    } 
    // here we check the rows, columns, and blocks the empty slot is in to see if the provided number is viable for that position 
    public boolean checkNum(int row, int column, int number){
        
        //checks the row
        for(int i = 0; i < puzzleSize; i++){
            if (puzzle[row][i] == number)
                return false;
        }
        //checks the column
        for(int i = 0; i < puzzleSize; i++){
            if (puzzle[i][column] == number)
                return false;
        }
        //checks the 3x3 blocks that the empty slot is in to see if that number was already used in that block (this starts in the top left of the block not the position of the empty slot)
        int blockRow = row - row % 3;
        int blockCol = column - column % 3;
        for (int r = blockRow; r < blockRow + 3; r++) {
            for (int c = blockCol; c < blockCol + 3; c++) {
                if (puzzle[r][c] == number) {
                    return false;
                }
            }
        }

        return true;
    }
    //prints a readable puzzle even for running the tests
    public void printPuzzle() {
        for (int i = 0; i < puzzleSize; i++) {
            for (int j = 0; j < puzzleSize; j++) {
                System.out.print(puzzle[i][j] + " ");
            }
            System.out.println();
        }
    }
    


    public static void main(String[] args) {
                Scanner input = new Scanner(System.in); //if you want to run all the tests comment out this line

        // All of the commentted code in this section is testing I did to run all the available files        
        // for (int fileNum = 1; fileNum <= 16; fileNum++) {
        //     for (int fileLetter = 0; fileLetter < 3; fileLetter++) {
        //         // Build filename (e.g., s01a, s02b, ..., s16c)
        //         String fileName = "s";
        //         if (fileNum < 10)
        //             fileName += "0" + fileNum;
        //         else
        //             fileName += fileNum;
    
        //         fileName += (char) ('a' + fileLetter) + ".txt";
                
                int[][] puzzle = new int[9][9];     
                System.out.println("Enter the file name of the puzzle:");       //if you want to run all the tests comment out this line
                String fileName = input.nextLine();     //if you want to run all the tests comment out this line
                try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                    for (int i = 0; i < 9; i++) {
                        String[] line = br.readLine().trim().split("\\s+");
                        for (int j = 0; j < 9; j++) {
                            puzzle[i][j] = Integer.parseInt(line[j]);
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Could not read file: " + fileName);
                    //continue;
                }
    
                System.out.println("Solving: " + fileName);
    
                sudoku mySudoku = new sudoku(puzzle);
    
                if (mySudoku.solvePuzzle()) {
                    mySudoku.printPuzzle();
                    System.out.println(); 
                } else {
                    System.out.println("No solution found.\n");
                }
        //    }
      //  }
    }
    
    
}
