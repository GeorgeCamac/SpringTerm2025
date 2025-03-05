import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class run {
    public static void main(String[] args) {
        Memory memory = new Memory(60, 20); // Example: 100 bytes total, 20-byte fixed partitions
        List<Job> jobQueue = new ArrayList<>(Arrays.asList(
                new Job(1, 15, 3), new Job(2, 13, 2), new Job(3, 10, 4),
                new Job(4, 17, 1), new Job(5, 5, 5)));

        // Apply allocation strategies
        System.out.println("Applying First Fit:");
        for (Job job : jobQueue) {
            memory.firstFit(job);
        }
        memory.displayMemory();
        
        // Simulate time steps
        for (int i = 0; i < 5; i++) {
            memory.simulateTime();
            memory.displayMemory();
        }
    }
}
