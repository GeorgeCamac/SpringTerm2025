import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class memory{

        public static void LRU(int pageFrames, Queue<Integer> pages) {
            LinkedList<Integer> memoryBlocks = new LinkedList<>(); // Stores pages in LRU order
            int pageFaults = 0;

            while (!pages.isEmpty()) {  // Process each page in order
                int page = pages.poll();  // Get the next page
            
                if (memoryBlocks.contains(page)) {  
                    // If page is in memory remove the page to add it to the most recently used position
                    memoryBlocks.remove((Integer) page);
                } 
                else {  
                    // Page fault occurs
                    if (memoryBlocks.size() >= pageFrames) {
                        memoryBlocks.removeFirst();  // Remove least recently used page
                    }

                    pageFaults++;
                }
            
            memoryBlocks.addLast(page);  // Insert page at the most recently used position
           // System.out.println("Memory: " + memoryBlocks);
        }

        System.out.println("Total Page Faults: " + pageFaults);
    }

        public static void FIFO(int pageFrames, Queue<Integer> pages) {
            LinkedList<Integer> memoryBlocks = new LinkedList<>();
            int pageFaults = 0;
    
            for (int page : pages) {
                if (!memoryBlocks.contains(page)) {  // Page fault occurs
                    if (memoryBlocks.size() >= pageFrames) {
                        memoryBlocks.removeFirst();  // Remove oldest page
                    }
                    memoryBlocks.addLast(page);  // Add new page
                    pageFaults++;
                }
               // System.out.println("Memory: " + memoryBlocks);
            }
    
            System.out.println("Total Page Faults: " + pageFaults);  
        }
        
        public static void runTests(){
            // Loops i through 2 to 5 
            for(int i = 2; i <= 5; i ++){
                System.out.println();
                System.out.println("------------------------------------------------");
                System.out.println();
                System.out.println("Here is the Fifo output for memory with " + i + " blocks");
                Queue<Integer> pages = new LinkedList<>(Arrays.asList(7,3,5,1,6,2,8,4,3,1,2,5,6,8,7,4,3,4,7,1,8,2,3,6,7,4,2,6,8,4,7,9,6,4,3,5,7,8,4,4,6,7,9,5,2,8,1,6,7,4,5,3,8,2,1,6,7,4,8,3,5,1,6,2,7,4,3,8,5,5,6,5,2,2,5,6,7,8,2,5,7,8,9,4,6,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,8,5,1,6,7,2,4,3,8,5,1,6,1,2,4,1,4,6,2,7,8,4,7,3,8,4,3,6,8,8,4,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4));
                int pageFrames = i; // Change this between 2 to 5 as needed
                System.out.println("Total number of pages: " + pages.size());
                FIFO(pageFrames, pages);
                
                
            }
            // Loops i through 2 to 5 
            for(int i = 2; i <= 5; i ++){
                System.out.println();
                System.out.println("------------------------------------------------");
                System.out.println();
                System.out.println("Here is the LRU output for memory with " + i + " blocks");
                Queue<Integer> pages = new LinkedList<>(Arrays.asList(7,3,5,1,6,2,8,4,3,1,2,5,6,8,7,4,3,4,7,1,8,2,3,6,7,4,2,6,8,4,7,9,6,4,3,5,7,8,4,4,6,7,9,5,2,8,1,6,7,4,5,3,8,2,1,6,7,4,8,3,5,1,6,2,7,4,3,8,5,5,6,5,2,2,5,6,7,8,2,5,7,8,9,4,6,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,8,5,1,6,7,2,4,3,8,5,1,6,1,2,4,1,4,6,2,7,8,4,7,3,8,4,3,6,8,8,4,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4,3,5,8,1,6,2,7,4,3,5,8,1,6,7,2,4));
                int pageFrames = i; // Change this between 2 to 5 as needed
                System.out.println("Total number of pages: " + pages.size());
                LRU(pageFrames, pages);
                
                
            }
            System.out.println();
                System.out.println("------------------------------------------------");
                System.out.println();
        }

        
        public static void main(String[] args) {
            runTests();
        }
    }
    