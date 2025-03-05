import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import java.util.Queue;


class Memory {
    List<Partition> partitions;
    Queue<Job> jobQueue;
    List<Job> activeJobs;
    private int lastAllocatedIndex = 0; // For Next Fit

    public Memory(int memorySize, int partitionSize) {
        partitions = new ArrayList<>();
        jobQueue = new LinkedList<>();
        activeJobs = new ArrayList<>();
        int start = 0;
        while (start + partitionSize <= memorySize) {
            partitions.add(new Partition(start, partitionSize));
            start += partitionSize;
        }
    }

    // First Fit Allocation
    public boolean firstFit(Job job) {
        for (Partition partition : partitions) {
            if (partition.isFree && partition.size >= job.size) {
                allocate(partition, job);
                return true;
            }
        }
        jobQueue.add(job);
        return false;
    }

    // Best Fit Allocation
    public boolean bestFit(Job job) {
        Partition bestPartition = null;
        for (Partition partition : partitions) {
            if (partition.isFree && partition.size >= job.size) {
                if (bestPartition == null || partition.size < bestPartition.size) {
                    bestPartition = partition;
                }
            }
        }
        if (bestPartition != null) {
            allocate(bestPartition, job);
            return true;
        }
        jobQueue.add(job);
        return false;
    }

    // Worst Fit Allocation
    public boolean worstFit(Job job) {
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
    public boolean nextFit(Job job) {
        int count = 0;
        while (count < partitions.size()) {
            Partition partition = partitions.get(lastAllocatedIndex);
            if (partition.isFree && partition.size >= job.size) {
                allocate(partition, job);
                lastAllocatedIndex = (lastAllocatedIndex + 1) % partitions.size();
                return true;
            }
            lastAllocatedIndex = (lastAllocatedIndex + 1) % partitions.size();
            count++;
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

    // Display Memory Status
    public void displayMemory() {
        System.out.println("Memory Snapshot:");
        for (Partition partition : partitions) {
            System.out.println("Address: " + partition.startAddress + " | Size: " + partition.size +
                    " | Status: " + (partition.isFree ? "Free" : "Occupied by Job " + partition.job.id));
        }
    }
}