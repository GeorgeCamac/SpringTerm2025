import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class run {
    public static void main(String[] args) {
         // Example: 60 bytes total, 20-byte fixed partitions
        List<Job> jobQueue = new ArrayList<>(Arrays.asList(
                new Job(1, 15, 3), new Job(2, 13, 2), new Job(3, 10, 4),
                new Job(4, 17, 1), new Job(5, 5, 5)));
                Memory memory = new Memory(60, 20);
        // Load jobs into memory
        memory.jobQueue.addAll(jobQueue);

        // Apply First Fit
        System.out.println("Applying First Fit:");
        memory.firstFitAllocation();
        memory.displayMemory();

        // Simulate time steps
        for (int i = 0; i < 5; i++) {
            memory.simulateTime();
            memory.displayMemory();
        }
        System.out.println();
        // Reset memory
        memory.resetMemory();
        memory.jobQueue.addAll(jobQueue);

        // Apply Best Fit
        System.out.println("Applying Best Fit:");
        memory.bestFitAllocation();
        memory.displayMemory();

        // Simulate time steps
        for (int i = 0; i < 5; i++) {
            memory.simulateTime();
            memory.displayMemory();
        }
        System.out.println();
        // Reset memory
        memory.resetMemory();
        memory.jobQueue.addAll(jobQueue);

        // Apply Worst Fit
        System.out.println("Applying Worst Fit:");
        memory.worstFitAllocation();
        memory.displayMemory();

        // Simulate time steps
        for (int i = 0; i < 5; i++) {
            memory.simulateTime();
            memory.displayMemory();
        }
        System.out.println();
        // Reset memory
        memory.resetMemory();
        memory.jobQueue.addAll(jobQueue);

        // Apply Next Fit
        System.out.println("Applying Next Fit:");
        memory.nextFitAllocation();
        memory.displayMemory();

        // Simulate time steps
        for (int i = 0; i < 5; i++) {
            memory.simulateTime();
            memory.displayMemory();
        }
    }
}
