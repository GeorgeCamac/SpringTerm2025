import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Memory {
    
    @SuppressWarnings({ "rawtypes", "unchecked" })
    List<Blocks> memoryBlocks = new LinkedList();
   
    @SuppressWarnings({ "unchecked", "rawtypes" })
    List<Job> jobs = new LinkedList();

    // Fragmentation accumulators
    private int totalInternalFragmentation = 0;
    private int totalExternalFragmentation = 0;
    private int timeSteps = 0;

    // Fixed allocation constructor
    public Memory(List<Job> jobs, List<Blocks> blocks) {
        this.memoryBlocks = blocks;
        this.jobs = jobs;
    }
    
    // ---------------- Allocation Methods ----------------

    public void firstFit() {
        for (Blocks block : memoryBlocks) {
            for (Job job : jobs) {
                if (block.getSize() >= job.getJobSize() && block.occupied == 0 
                        && !job.isComplete() && !job.inMemory()) {
                    block.addJob(job);
                    System.out.println("Job " + job.getJobID() + " allocated to Block " + block.getID());
                    job.setInMemory();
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
                    if (block.getSize() >= job.getJobSize() && block.occupied == 0) {
                        if (block.getSize() > maxSize) {
                            worstBlock = block;
                            maxSize = block.getSize();
                        }
                    }
                }
                if (worstBlock != null) {
                    worstBlock.addJob(job);
                    System.out.println("Job " + job.getJobID() + " allocated to Block " + worstBlock.getID() + " (Worst Fit)");
                    job.setInMemory();
                }
            }
        }
        displayMemoryBlocks();
    }

    public int nextFitIndex = 0;
    public void nextFit() {
        // Iterate over each job that isn't complete and isn't already in memory
        for (Job job : jobs) {
            if (!job.isComplete() && !job.inMemory()) {
                int initialIndex = nextFitIndex;
                boolean allocated = false;
                do {
                    Blocks block = memoryBlocks.get(nextFitIndex);
                    if (block.getSize() >= job.getJobSize() && block.occupied == 0) {
                        block.addJob(job);
                        System.out.println("Job " + job.getJobID() + " allocated to Block " + block.getID() + " (Next Fit)");
                        job.setInMemory();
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
                    if (block.getSize() >= job.getJobSize() && block.occupied == 0) {
                        int difference = block.getSize() - job.getJobSize();
                        if (difference < smallestDifference) {
                            smallestDifference = difference;
                            bestBlock = block;
                        }
                    }
                }
                if (bestBlock != null) {
                    bestBlock.addJob(job);
                    System.out.println("Job " + job.getJobID() + " allocated to Block " + bestBlock.getID() + " (Best Fit)");
                    job.setInMemory();
                } else {
                    System.out.println("Job " + job.getJobID() + " could not be allocated (Best Fit)");
                }
            }
        }
        displayMemoryBlocks();
    }

    // ---------------- Simulation Runner Methods ----------------

    // Each run method resets fragmentation accumulators and records fragmentation at each time step.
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
            block.incrementTime();
            if (block.getJob() != null && !block.isOccupied()) {
                System.out.println("Job " + block.getJob().getJobID() + " is complete and is being removed");
                block.getJob().setComplete();
                // Clear the job from the block after completion
                block.addJob(null);
            }
        }
    }

    // Computes fragmentation snapshot at the current time step.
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

    // Records the fragmentation snapshot into the cumulative totals.
    public void updateFragmentation() {
        int[] snapshot = computeFragmentationSnapshot();
        totalInternalFragmentation += snapshot[0];
        totalExternalFragmentation += snapshot[1];
        timeSteps++;
    }

    // Displays the average fragmentation over all time steps for the simulation run.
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
        System.out.printf("%-10s %-10s %-25s\n", "BlockID", "Size", "Job (ID, Size, Duration)");
        System.out.println("------------------------------------------------------------");
        for (Blocks block : memoryBlocks) {
            String jobInfo = "Empty";
            if (block.getJob() != null) {
                Job job = block.getJob();
                jobInfo = "Job " + job.getJobID() + " (" + job.getJobSize() + ", " + job.getJobDuration() + ")";
            }
            System.out.printf("%-10d %-10d %-25s\n", block.getID(), block.getSize(), jobInfo);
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

    // Creates a deep copy of the given Memory instance.
    public static Memory duplicateMemory(Memory original) {
        List<Job> newJobs = new LinkedList<>();
        for (Job job : original.jobs) {
            newJobs.add(new Job(job)); // Uses Job's copy constructor
        }
        List<Blocks> newBlocks = new LinkedList<>();
        for (Blocks block : original.memoryBlocks) {
            newBlocks.add(new Blocks(block)); // Uses Blocks' copy constructor
        }
        return new Memory(newJobs, newBlocks);
    }

    public static Memory createSampleMemory() {
        List<Blocks> blocks = new LinkedList<>();
        // Define sample blocks.
        blocks.add(new Blocks(0, 25)); // Block 0: size 25
        blocks.add(new Blocks(1, 35)); // Block 1: size 35
        blocks.add(new Blocks(2, 40)); // Block 2: size 40
        blocks.add(new Blocks(3, 30)); // Block 3: size 30

        List<Job> jobs = new LinkedList<>();
        // Round 1 jobs.
        jobs.add(new Job(20, 1, 0));  // Job 0: size 20, duration 1
        jobs.add(new Job(28, 3, 1));  // Job 1: size 28, duration 3
        // Round 2 jobs.
        jobs.add(new Job(15, 2, 2));  // Job 2: size 15, duration 2
        jobs.add(new Job(25, 2, 3));  // Job 3: size 25, duration 2
        jobs.add(new Job(30, 3, 4));  // Job 4: size 30, duration 3
        // Round 3 jobs.
        jobs.add(new Job(18, 2, 5));  // Job 5: size 18, duration 2
        jobs.add(new Job(22, 3, 6));  // Job 6: size 22, duration 3

        return new Memory(jobs, blocks);
    }
    

    // ---------------- User Input ----------------

    @SuppressWarnings("resource")
    public static Memory createMemory() {
        Scanner input = new Scanner(System.in);
        int userInput = 1;
        String jobInput = "1";
        List<Blocks> newBlocks = new LinkedList<>();
        List<Job> newJobs = new LinkedList<>();
        int id = 0;

        while (userInput != 0) {
            System.out.println("Input the size of the block, input 0 if you are finished:");
            userInput = input.nextInt();
            if (userInput == 0)
                break;
            Blocks block = new Blocks(id, userInput);
            newBlocks.add(block);
            id++;
        }

        id = 0;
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
        return new Memory(newJobs, newBlocks);
    }
    // ---------------- Main and Method Runner ----------------

    public static void runMethods() {
        // Create one Memory instance from user input
       // Memory original = createMemory();
        Memory original = createSampleMemory();

        // Duplicate it for each allocation method so they use the same input
        Memory firstFitMemory = duplicateMemory(original);
        Memory worstFitMemory = duplicateMemory(original);
        Memory nextFitMemory = duplicateMemory(original);
        Memory bestFitMemory = duplicateMemory(original);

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
}
