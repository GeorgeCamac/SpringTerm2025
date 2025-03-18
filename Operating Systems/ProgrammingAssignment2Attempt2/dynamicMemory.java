import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Comparator;

public class dynamicMemory {
    List<Blocks> memoryBlocks = new LinkedList<>();
    List<Job> jobs = new LinkedList<>();

    // Fragmentation accumulators
    private int totalInternalFragmentation = 0;
    private int totalExternalFragmentation = 0;
    private int timeSteps = 0;
    private int nextFitIndex = 0;

    // Dynamic allocation constructor: creates one large free block of the given total memory size.
    public dynamicMemory(List<Job> jobs, int size) {
        this.jobs = jobs;
        memoryBlocks = new LinkedList<>();
        memoryBlocks.add(new Blocks(0, size, 0));  // one big free block with start address 0
    }

    // Helper method for dynamic allocation splitting.
    // Allocates a job into the given block; if the block is larger than the job, it splits the block.
    private void allocateJobDynamic(Blocks block, Job job) {
        int jobSize = job.getJobSize();
        int originalSize = block.getSize();
        if (originalSize == jobSize) {
            block.addJob(job);
        } else if (originalSize > jobSize) {
            // Allocate job in this block and split it.
            block.addJob(job);
            int leftover = originalSize - jobSize;
            // Update the current block's size to exactly the job size.
            block.setSize(jobSize);
            // Create a new free block for the leftover space.
            int newStart = block.getStart() + jobSize;
            int newId = memoryBlocks.size(); // simple new id assignment
            Blocks newBlock = new Blocks(newId, leftover, newStart);
            memoryBlocks.add(newBlock);
        }
        job.setInMemory();
        System.out.println("Job " + job.getJobID() + " allocated to Block " + block.getID());
    }

    // ---------------- Merging Free Blocks ----------------
    // Sorts the memory blocks by their start address and merges adjacent free blocks.
    private void mergeFreeBlocks() {
        // Sort memory blocks by starting address.
        memoryBlocks.sort(Comparator.comparingInt(Blocks::getStart));
        List<Blocks> mergedBlocks = new LinkedList<>();
        Blocks current = null;
        for (Blocks block : memoryBlocks) {
            if (block.getJob() != null) { // allocated block
                if (current != null) {
                    mergedBlocks.add(current);
                    current = null;
                }
                mergedBlocks.add(block);
            } else { // free block
                if (current == null) {
                    current = new Blocks(block);
                } else {
                    // Merge if the free blocks are adjacent.
                    if (current.getStart() + current.getSize() == block.getStart()) {
                        current.setSize(current.getSize() + block.getSize());
                    } else {
                        mergedBlocks.add(current);
                        current = new Blocks(block);
                    }
                }
            }
        }
        if (current != null) {
            mergedBlocks.add(current);
        }
        memoryBlocks = mergedBlocks;
    }

    // ---------------- Allocation Methods ----------------

    public void firstFit() {
        for (Job job : jobs) {
            if (!job.isComplete() && !job.inMemory()) {
                for (Blocks block : memoryBlocks) {
                    if (block.getJob() == null && block.getSize() >= job.getJobSize()) {
                        allocateJobDynamic(block, job);
                        break;
                    }
                }
            }
        }
        displayMemoryBlocks();
    }

    public void worstFit() {
        for (Job job : jobs) {
            if (!job.isComplete() && !job.inMemory()) {
                Blocks worstBlock = null;
                int maxSize = 0;
                for (Blocks block : memoryBlocks) {
                    if (block.getJob() == null && block.getSize() >= job.getJobSize()) {
                        if (block.getSize() > maxSize) {
                            worstBlock = block;
                            maxSize = block.getSize();
                        }
                    }
                }
                if (worstBlock != null) {
                    allocateJobDynamic(worstBlock, job);
                    System.out.println(" (Worst Fit)");
                }
            }
        }
        displayMemoryBlocks();
    }

    public void nextFit() {
        for (Job job : jobs) {
            if (!job.isComplete() && !job.inMemory()) {
                int initialIndex = nextFitIndex;
                boolean allocated = false;
                do {
                    Blocks block = memoryBlocks.get(nextFitIndex);
                    if (block.getJob() == null && block.getSize() >= job.getJobSize()) {
                        allocateJobDynamic(block, job);
                        System.out.println(" (Next Fit)");
                        allocated = true;
                        nextFitIndex = (nextFitIndex + 1) % memoryBlocks.size();
                        break;
                    }
                    nextFitIndex = (nextFitIndex + 1) % memoryBlocks.size();
                } while (nextFitIndex != initialIndex);
                if (!allocated) {
                    System.out.println("Job " + job.getJobID() + " could not be allocated (Next Fit)");
                }
            }
        }
        displayMemoryBlocks();
    }

    public void bestFit() {
        for (Job job : jobs) {
            if (!job.isComplete() && !job.inMemory()) {
                Blocks bestBlock = null;
                int smallestDifference = Integer.MAX_VALUE;
                for (Blocks block : memoryBlocks) {
                    if (block.getJob() == null && block.getSize() >= job.getJobSize()) {
                        int difference = block.getSize() - job.getJobSize();
                        if (difference < smallestDifference) {
                            smallestDifference = difference;
                            bestBlock = block;
                        }
                    }
                }
                if (bestBlock != null) {
                    allocateJobDynamic(bestBlock, job);
                    System.out.println(" (Best Fit)");
                } else {
                    System.out.println("Job " + job.getJobID() + " could not be allocated (Best Fit)");
                }
            }
        }
        displayMemoryBlocks();
    }

    // ---------------- Simulation Runner Methods ----------------

    public void runfirstFit() {
        int jobsCompleted = 0;
        totalInternalFragmentation = 0;
        totalExternalFragmentation = 0;
        timeSteps = 0;
        while (jobs.size() > jobsCompleted) {
            jobsCompleted = 0;
            firstFit();
            incrementTime();
            updateFragmentation();
            for (Job job : jobs) {
                if (job.isComplete())
                    jobsCompleted++;
            }
        }
    }

    public void runWorstFit() {
        int jobsCompleted = 0;
        totalInternalFragmentation = 0;
        totalExternalFragmentation = 0;
        timeSteps = 0;
        while (jobs.size() > jobsCompleted) {
            jobsCompleted = 0;
            worstFit();
            incrementTime();
            updateFragmentation();
            for (Job job : jobs) {
                if (job.isComplete())
                    jobsCompleted++;
            }
        }
    }

    public void runNextFit() {
        int jobsCompleted = 0;
        totalInternalFragmentation = 0;
        totalExternalFragmentation = 0;
        timeSteps = 0;
        while (jobs.size() > jobsCompleted) {
            jobsCompleted = 0;
            nextFit();
            incrementTime();
            updateFragmentation();
            for (Job job : jobs) {
                if (job.isComplete())
                    jobsCompleted++;
            }
        }
    }

    public void runBestFit() {
        int jobsCompleted = 0;
        totalInternalFragmentation = 0;
        totalExternalFragmentation = 0;
        timeSteps = 0;
        while (jobs.size() > jobsCompleted) {
            jobsCompleted = 0;
            bestFit();
            incrementTime();
            updateFragmentation();
            for (Job job : jobs) {
                if (job.isComplete())
                    jobsCompleted++;
            }
        }
    }

    // ---------------- Time Increment and Fragmentation Calculation ----------------

    public void incrementTime() {
        for (Blocks block : memoryBlocks) {
            if (block.getJob() != null) {
                block.incrementTime();
                if (!block.isOccupied()) {
                    System.out.println("Job " + block.getJob().getJobID() + " is complete and is being removed");
                    block.getJob().setComplete();
                    block.addJob(null);  // free the block
                }
            }
        }
        // Merge adjacent free blocks after updating time
        mergeFreeBlocks();
    }

    public int[] computeFragmentationSnapshot() {
        int internalFrag = 0;
        int externalFrag = 0;
        for (Blocks block : memoryBlocks) {
            Job job = block.getJob();
            if (job != null) {
                internalFrag += (block.getSize() - job.getJobSize());
            } else {
                externalFrag += block.getSize();
            }
        }
        return new int[]{internalFrag, externalFrag};
    }

    public void updateFragmentation() {
        int[] snapshot = computeFragmentationSnapshot();
        totalInternalFragmentation += snapshot[0];
        totalExternalFragmentation += snapshot[1];
        timeSteps++;
    }

    public void displayAverageFragmentation(String methodName) {
        double avgInternal = timeSteps == 0 ? 0 : (double) totalInternalFragmentation / timeSteps;
        double avgExternal = timeSteps == 0 ? 0 : (double) totalExternalFragmentation / timeSteps;
        System.out.println("\n" + methodName + " - Average Fragmentation over " + timeSteps + " time steps:");
        System.out.printf("  Internal Fragmentation: %.2f\n", avgInternal);
        System.out.printf("  External Fragmentation: %.2f\n", avgExternal);
    }

    // ---------------- Display Methods ----------------

    public void displayMemoryBlocks() {
        System.out.println("\nMemory Blocks:");
        System.out.println("------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-25s %-10s\n", "BlockID", "Size", "Job (ID, Size, Duration)", "Start");
        System.out.println("------------------------------------------------------------");
        for (Blocks block : memoryBlocks) {
            String jobInfo = "Empty";
            if (block.getJob() != null) {
                Job job = block.getJob();
                jobInfo = "Job " + job.getJobID() + " (" + job.getJobSize() + ", " + job.getJobDuration() + ")";
            }
            System.out.printf("%-10d %-10d %-25s %-10d\n", block.getID(), block.getSize(), jobInfo, block.getStart());
        }
        System.out.println("------------------------------------------------------------");
    }

    public void displayJobKey() {
        System.out.println("\nJob Key:");
        System.out.println("-----------------------------");
        System.out.printf("%-10s %-10s %-10s\n", "JobID", "Size", "Duration");
        System.out.println("-----------------------------");
        for (Job job : jobs) {
            System.out.printf("%-10d %-10d %-10d\n", job.getJobID(), job.getJobSize(), job.getJobDuration());
        }
        System.out.println("-----------------------------");
    }

    // Resets the jobs and blocks for a new simulation run.
    public void resetMemory() {
        for (Job job : jobs) {
            job.reset();
        }
        for (Blocks block : memoryBlocks) {
            block.addJob(null);
        }
    }

    // ---------------- Duplicate Memory for Consistent Input ----------------
    // Now uses the dynamic allocation constructor exclusively.
    public static dynamicMemory duplicateMemory(dynamicMemory original) {
        List<Job> newJobs = new LinkedList<>();
        for (Job job : original.jobs) {
            newJobs.add(new Job(job)); // Uses Job's copy constructor.
        }
        // Compute total memory size by summing the sizes of all blocks.
        int totalSize = 0;
        for (Blocks block : original.memoryBlocks) {
            totalSize += block.getSize();
        }
        return new dynamicMemory(newJobs, totalSize);
    }

    // For dynamic allocation sample input.
    public static dynamicMemory createSampleDynamicMemory() {
        int totalSize = 25 + 35 + 40 + 30; // 130 total memory size.
        List<Job> jobs = new LinkedList<>();
        jobs.add(new Job(20, 1, 0));
        jobs.add(new Job(28, 3, 1));
        jobs.add(new Job(15, 2, 2));
        jobs.add(new Job(25, 2, 3));
        jobs.add(new Job(30, 3, 4));
        jobs.add(new Job(18, 2, 5));
        jobs.add(new Job(22, 3, 6));
        return new dynamicMemory(jobs, totalSize);
    }

    // ---------------- Main and Method Runner ----------------

    public static void runMethods() {
        // Use the dynamic allocation sample input.
        dynamicMemory original = createSampleDynamicMemory();

        dynamicMemory firstFitMemory = duplicateMemory(original);
        dynamicMemory worstFitMemory = duplicateMemory(original);
        dynamicMemory nextFitMemory = duplicateMemory(original);
        dynamicMemory bestFitMemory = duplicateMemory(original);

        firstFitMemory.runfirstFit();
        firstFitMemory.displayJobKey();
        firstFitMemory.displayAverageFragmentation("First Fit");

        worstFitMemory.runWorstFit();
        worstFitMemory.displayJobKey();
        worstFitMemory.displayAverageFragmentation("Worst Fit");

        nextFitMemory.runNextFit();
        nextFitMemory.displayJobKey();
        nextFitMemory.displayAverageFragmentation("Next Fit");

        bestFitMemory.runBestFit();
        bestFitMemory.displayJobKey();
        bestFitMemory.displayAverageFragmentation("Best Fit");
        nextFitMemory.displayAverageFragmentation("Next Fit");
        worstFitMemory.displayAverageFragmentation("Worst Fit");
        firstFitMemory.displayAverageFragmentation("First Fit");
    }

    public static void main(String[] args) {
        runMethods();
    }

    // ---------------- User Input ----------------
    // Updated to only request a total memory size rather than multiple fixed blocks.
    @SuppressWarnings("resource")
    public static dynamicMemory createMemory() {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the total memory size:");
        int totalSize = input.nextInt();

        List<Job> newJobs = new LinkedList<>();
        String jobInput = "1";
        int id = 0;
        while (!jobInput.equals("0")) {
            System.out.println("Input the size of the job and duration of the job separated by comma, input 0 if you are finished:");
            jobInput = input.next();
            if (jobInput.equals("0"))
                break;
            String[] parts = jobInput.split(",");
            Job job = new Job(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), id);
            newJobs.add(job);
            id++;
        }
        return new dynamicMemory(newJobs, totalSize);
    }
}
