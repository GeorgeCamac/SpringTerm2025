import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import java.util.Queue;
import java.util.Comparator;

class Memory {
    List<Partition> partitions;
    Queue<Job> jobQueue;
    List<Job> activeJobs;
    List<Job> originalJobQueue;
    private int lastAllocatedIndex = 0; // For Next Fit

    public Memory(int memorySize, int partitionSize, List<Job> jobs) {
        partitions = new ArrayList<>();
        jobQueue = new LinkedList<>(jobs);
        activeJobs = new ArrayList<>();
        originalJobQueue = new ArrayList<>(); // Store deep copies of jobs for reset
        for (Job job : jobs) {
            originalJobQueue.add(new Job(job)); // Assuming Job has a copy constructor
        }
        int start = 0;
        while (start + partitionSize <= memorySize) {
            partitions.add(new Partition(start, partitionSize));
            start += partitionSize;
        }
    }

    private boolean firstFit(Job job) {
        for (Partition partition : partitions) {
            if (partition.isFree && partition.size >= job.size) {
                allocate(partition, job);
                return true;
            }
        }
        jobQueue.add(job);
        return false;
    }

    // First Fit Allocation 
    public void firstFitAllocation() {
        List<Job> sortedJobs = new ArrayList<>(jobQueue);
        jobQueue.clear();
        for (Job job : sortedJobs) {
            firstFit(job);
        }
    }

    // Best Fit Allocation 
    public void bestFitAllocation() {
        List<Job> sortedJobs = new ArrayList<>(jobQueue);
        sortedJobs.sort((a, b) -> Integer.compare(Math.abs(a.size - partitions.get(0).size), Math.abs(b.size - partitions.get(0).size)));
        jobQueue.clear();
        for (Job job : sortedJobs) {
            bestFit(job);
        }
    }
    
    private boolean bestFit(Job job) {
        Partition bestPartition = null;
        int minDifference = Integer.MAX_VALUE;
        for (Partition partition : partitions) {
            int difference = partition.size - job.size;
            if (partition.isFree && partition.size >= job.size && difference < minDifference) {
                bestPartition = partition;
                minDifference = difference;
            }
        }
        if (bestPartition != null) {
            allocate(bestPartition, job);
            return true;
        }
        jobQueue.add(job);
        return false;
    }

    // Worst Fit Allocation - Sort jobs by size (descending)
    public void worstFitAllocation() {
        List<Job> sortedJobs = new ArrayList<>(jobQueue);
        sortedJobs.sort(Comparator.comparingInt(job -> job.size)); // Smallest jobs first
        jobQueue.clear();
        for (Job job : sortedJobs) {
            worstFit(job);
        }
    }
    
    private boolean worstFit(Job job) {
        Partition worstPartition = null;
        for (Partition partition : partitions) {
            if (partition.isFree && partition.size >= job.size) {
                if (worstPartition == null || partition.size > worstPartition.size) {
                    worstPartition = partition;
                }
            }
        }
        if (worstPartition != null) {
            allocate(worstPartition, job);
            return true;
        }
        jobQueue.add(job);
        return false;
    }

    // Next Fit Allocation 
    public void nextFitAllocation() {
        List<Job> sortedJobs = new ArrayList<>(jobQueue);
        jobQueue.clear();
        for (Job job : sortedJobs) {
            nextFit(job);
        }
    }
    
    private boolean nextFit(Job job) {
        for (int i = partitions.size() - 1; i >= 0; i--) { // Search from bottom to top
            Partition partition = partitions.get(i);
            if (partition.isFree && partition.size >= job.size) {
                allocate(partition, job);
                lastAllocatedIndex = i;
                return true;
            }
        }
        jobQueue.add(job);
        return false;
    }

    // Allocate Job to Partition
    private void allocate(Partition partition, Job job) {
        partition.isFree = false;
        partition.job = job;
        if (!activeJobs.contains(job)) {
            activeJobs.add(job);
        }
        System.out.println("Job " + job.id + " allocated to memory at address " + partition.startAddress);
    }

    // Simulate Time and Deallocate Jobs
    public void simulateTime() {
        System.out.println("Simulating time step...");
        List<Job> jobsToRemove = new ArrayList<>();
        
        for (Job job : new ArrayList<>(activeJobs)) {
            job.duration--;
            if (job.duration <= 0) {
                jobsToRemove.add(job);
            }
        }
        
        for (Job job : jobsToRemove) {
            activeJobs.remove(job);
            deallocate(job.id);
        }
    }

    // Deallocate Job from Partition
    public void deallocate(int jobId) {
        for (Partition partition : partitions) {
            if (!partition.isFree && partition.job.id == jobId) {
                partition.isFree = true;
                System.out.println("Job " + jobId + " deallocated from address " + partition.startAddress);
                partition.job = null;
                break;
            }
        }
        checkWaitingJobs();
    }

    // Check and Allocate Waiting Jobs
    private void checkWaitingJobs() {
        Iterator<Job> iterator = jobQueue.iterator();
        while (iterator.hasNext()) {
            Job job = iterator.next();
            if (firstFit(job)) {
                iterator.remove();
                break;
            }
        }
    }

    // Reset Memory for Reuse
    public void resetMemory() {
        for (Partition partition : partitions) {
            partition.isFree = true;
            partition.job = null;
        }
        activeJobs.clear();
        jobQueue.clear();
        for (Job job : originalJobQueue) {
            job.resetDuration(); // Reset job duration before restoring
            jobQueue.add(new Job(job)); // Restore jobs from original copies
        }
        lastAllocatedIndex = 0;
        System.out.println("Memory and jobs have been reset.");
    }

    // Display Memory Status
    public void displayMemory() {
        System.out.println("Memory Snapshot:");
        for (Partition partition : partitions) {
            System.out.println("Address: " + partition.startAddress + " | Size: " + partition.size +
                    " | Status: " + (partition.isFree ? "Free" : "Occupied by Job " + partition.job.id));
        }
    }
}