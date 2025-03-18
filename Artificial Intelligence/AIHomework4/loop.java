import csis4463.PuzzleSolution;
import csis4463.SlidingTilePuzzle;
import csis4463.SlidingTilePuzzleSolver;

class loop{
    public static int[][] createPuzzle(int rows, int columns, int solutionLength, int interations){
        // in 0 is the number expanded states
        // in 1 is the number of generated states
        // in 2 is the number of max states
        int[][] stats = new int[3][6];
        for(int i = 1; i <= interations; i++){  // creates a for loop to make it loop through all iterations

            SlidingTilePuzzle puzzle = new SlidingTilePuzzle(rows, columns, solutionLength);     // creates a puzzle window

            PuzzleSolution ucsSolution = SlidingTilePuzzleSolver.uniformCostSearch(puzzle);                             //
            PuzzleSolution aStarMissedTileSolution = SlidingTilePuzzleSolver.AStarSearchMisplacedTiles(puzzle);         //
            PuzzleSolution aStarManhattanSolution = SlidingTilePuzzleSolver.AStarSearchManhattanDistance(puzzle);       //      creates puzzles solutions for each method
            PuzzleSolution idSolution = SlidingTilePuzzleSolver.iterativeDeepening(puzzle);                             //    
            PuzzleSolution idaStarMissedTileSolution = SlidingTilePuzzleSolver.idaStarMisplacedTiles(puzzle);           //
            PuzzleSolution idaStarManhattanSolution = SlidingTilePuzzleSolver.idaStarManhattanDistance(puzzle);         //
            
            stats[0][0] += ucsSolution.getNumberOfStatesExpanded();                     //
            stats[1][0] += (int)ucsSolution.getNumGenerated();                          //
            stats[2][0] += ucsSolution.getNumberOfStatesInMemory();                     //
            stats[0][1] += aStarMissedTileSolution.getNumberOfStatesExpanded();         //  
            stats[1][1] += (int)aStarMissedTileSolution.getNumGenerated();              //  
            stats[2][1] += aStarMissedTileSolution.getNumberOfStatesInMemory();         //
            stats[0][2] += aStarManhattanSolution.getNumberOfStatesExpanded();          //
            stats[1][2] += (int)aStarManhattanSolution.getNumGenerated();               //
            stats[2][2] += aStarManhattanSolution.getNumberOfStatesInMemory();          //          this applies the values to their respective spot in the 2 dimensional array 
            stats[0][3] += idSolution.getNumberOfStatesExpanded();                      //          row 0 is for expanded states
            stats[1][3] += (int)idSolution.getNumGenerated();                           //          row 1 is for generated states          
            stats[2][3] += idSolution.getNumberOfStatesInMemory();                      //          row 2 is for max states in memory
            stats[0][4] += idaStarMissedTileSolution.getNumberOfStatesExpanded();       //          column 0 is for UCS
            stats[1][4] += (int)idaStarMissedTileSolution.getNumGenerated();            //          Column 1 is for A* missed tile
            stats[2][4] += idaStarMissedTileSolution.getNumberOfStatesInMemory();       //          Column 2 is for A* manhattan
            stats[0][5] += idaStarManhattanSolution.getNumberOfStatesExpanded();        //          Column 3 is for ID
            stats[1][5] += (int)idaStarManhattanSolution.getNumGenerated();             //          Column 4 is for ID missed tile
            stats[2][5] += idaStarManhattanSolution.getNumberOfStatesInMemory();        //          Column 5 is for ID manhattan 
            
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 6; j++){
                stats[i][j] = stats[i][j] / interations;    //  finds the average after going through all iterations of the intial for loop
            }
        }
        return stats;
        
    }
    public static void runAssignment(){
        
        int[][] solution2 = createPuzzle(3, 3, 2, 100);     //
        int[][] solution4 =createPuzzle(3, 3, 4, 100);      //
        int[][] solution6 = createPuzzle(3, 3, 6, 100);     //      these run the iterations for all the needed solution lengths
        int[][] solution8 = createPuzzle(3, 3, 8, 100);     //
        int[][] solution10 = createPuzzle(3, 3, 10, 100);   //  
        int[][] solution12 = createPuzzle(3, 3, 12, 100);   //
    System.out.println("Num States Expanded");
    System.out.printf("%-3s %-10s %-10s %-10s %-10s %-10s %-10s%n","L", "UCS", "A*1", "A*2", "ID", "IDA*1", "IDA*2");   //prints the top of the table
        printFormattedRow(2, solution2[0]);         //
        printFormattedRow(4, solution4[0]);         //
        printFormattedRow(6, solution6[0]);         //  this calls for the array for num states of all solution values sending them to the formatprint method
        printFormattedRow(8, solution8[0]);         //
        printFormattedRow(10, solution10[0]);       //
        printFormattedRow(12, solution12[0]);       //
    System.out.println();
    System.out.println("Num States Generated");
    System.out.printf("%-3s %-10s %-10s %-10s %-10s %-10s %-10s%n","L", "UCS", "A*1", "A*2", "ID", "IDA*1", "IDA*2");
        printFormattedRow(2, solution2[1]);         //
        printFormattedRow(4, solution4[1]);         //  
        printFormattedRow(6, solution6[1]);         //   this calls for the array for num states of all solution values sending them to the formatprint method
        printFormattedRow(8, solution8[1]);         //
        printFormattedRow(10, solution10[1]);       //
        printFormattedRow(12, solution12[1]);       //
    System.out.println();
    System.out.println("Max States in Memory");
    System.out.printf("%-3s %-10s %-10s %-10s %-10s %-10s %-10s%n","L", "UCS", "A*1", "A*2", "ID", "IDA*1", "IDA*2");
        printFormattedRow(2, solution2[2]);         //
        printFormattedRow(4, solution4[2]);         //
        printFormattedRow(6, solution6[2]);         //  
        printFormattedRow(8, solution8[2]);         //  this calls for the array for num states of all solution values sending them to the formatprint method
        printFormattedRow(10, solution10[2]);       //
        printFormattedRow(12, solution12[2]);       //
}


public static void printFormattedRow(int solutionLength, int[] data) {
    System.out.printf("%-3d %-10d %-10d %-10d %-10d %-10d %-10d%n",
                      solutionLength, data[0], data[1], data[2], data[3], data[4], data[5]);
}
    public static void main(String[] args) {
      runAssignment();
    }
}