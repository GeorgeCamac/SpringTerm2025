import java.util.*;
public class runScheduler {

    // Runs FCFS
    static List<Job> FCFS(List<Job> jobs) {
        jobs.sort(Comparator.comparingInt(j -> j.arrivalTime)); // Uses the comparator to order from smallest to largest in terms of arrival time
        int time = 0;
        for (Job job : jobs) {                          // Loops through the jobs to start the time and run the jobs collected the time needed to complete it
            time = Math.max(time, job.arrivalTime);
            job.startTime = time;
            time += job.runTime;
            job.finishTime = time;
        }
        return jobs;
    }
    // Runs SJN
    static List<Job> SJN(List<Job> jobs) {
        List<Job> complete = new ArrayList<>();
        List<Job> readyJobs = new ArrayList<>();
        int time = 0;

        while (complete.size() < jobs.size()) {                // Add jobs that have arrived and are not in readyJobs or complete                   
            for (Job j : jobs)
                if (!complete.contains(j) && !readyJobs.contains(j) && j.arrivalTime <= time)
                    readyJobs.add(j);

            if (readyJobs.isEmpty()) {                          // If no jobs are ready increase the time
                time++;
                continue;
            }
               // Select the job with the shortest run time
            readyJobs.sort(Comparator.comparingInt(j -> j.runTime));    // Uses the comparator to order from smallest to largest in terms of run time
            Job job = readyJobs.remove(0);
            job.startTime = time;
            time += job.runTime;
            job.finishTime = time;
            complete.add(job);
        }

        return jobs;
    }
        // Runs SRT
    static List<Job> SRT(List<Job> jobs) {
        List<Job> complete = new ArrayList<>();
        List<Job> readyJobs = new ArrayList<>();
        int time = 0;

        while (complete.size() < jobs.size()) {
            // Add newly arrived jobs at current time
            for (Job j : jobs)
                if (j.arrivalTime == time)
                readyJobs.add(j);

                readyJobs.sort(Comparator.comparingInt(j -> j.remainingTime));
            
            if (!readyJobs.isEmpty()) {
                Job job = readyJobs.get(0);
                if (job.startTime == -1) job.startTime = time; // Set start time if not started yet
                job.remainingTime--; // Decrement remaining time 
                if (job.remainingTime == 0) { // If job completes add and remove for complete
                    job.finishTime = time + 1;
                    complete.add(job);
                    readyJobs.remove(job);
                }
            }

            time++;
        }

        return jobs;
    }
    // Runs Round Robin
    static List<Job> roundRobin(List<Job> jobs, int specifications ) {
        Queue<Job> queue = new LinkedList<>();
        List<Job> complete = new ArrayList<>();
        int time = 0;
        Set<Job> inQueue = new HashSet<>();

        while (complete.size() < jobs.size()) {         
            for (Job j : jobs)
                if (j.arrivalTime <= time && j.remainingTime > 0 && !inQueue.contains(j)) {         // Add to the queue any newly arrived jobs that are not already in the queue
                    queue.add(j);
                    inQueue.add(j);
                }
            // If queue is empty, add time
            if (queue.isEmpty()) {
                time++;
                continue;
            }

            // Remove job and run it for up to "specifications" time 
            Job job = queue.poll();
            int execute = Math.min(job.remainingTime, specifications);
            if (job.startTime == -1) job.startTime = time;
            time += execute;
            job.remainingTime -= execute;
                // Add any new jobs during the execution
            for (Job j : jobs)
                if (j.arrivalTime <= time && j.remainingTime > 0 && !inQueue.contains(j)) {
                    queue.add(j);
                    inQueue.add(j);
                }
                 // Re-add the job if it's not finished
            if (job.remainingTime > 0) {
                queue.add(job);
            } else {
                job.finishTime = time;
                complete.add(job);
                inQueue.remove(job);
            }
        }

        return jobs;
    }
    // run method for running any kind of method to get and display the information
    static void run(String name, List<Job> jobs) {
        System.out.println("\n=== " + name + " ===");
        System.out.printf("%-6s %-12s %-12s %-12s\n", "Job", "Waiting", "Turnaround", "Finish");

        double totalWait = 0, totalTurn = 0;
        for (Job job : jobs) {
            int wait = job.getWaitingTime();
            int turn = job.getTurnaroundTime();
            totalWait += wait;
            totalTurn += turn;

            System.out.printf("J%-5d %-12d %-12d %-12d\n",
                    job.id, wait, turn, job.finishTime);
        }

        System.out.printf("Avg   %-12.2f %-12.2f\n", totalWait / jobs.size(), totalTurn / jobs.size());
    }
    // creates a job array that will not effect the intial job array
    static List<Job> copyJobs(Job[] jobs) {
        List<Job> copy = new ArrayList<>();
        for (Job j : jobs) {
            copy.add(new Job(j.id, j.arrivalTime, j.runTime));
        }
        return copy;
    }

    public static void main(String[] args) {
        Job[] inputJobs = {
            new Job(1, 0, 8),
            new Job(2, 1, 4),
            new Job(3, 2, 9),
            new Job(4, 3, 5),
            new Job(5, 4, 3),
            new Job(6, 5, 2)
        };

        run("FCFS", FCFS(copyJobs(inputJobs)));
        run("SJN", SJN(copyJobs(inputJobs)));
        run("SRT", SRT(copyJobs(inputJobs)));
        run("Round Robin (Q=4)", roundRobin(copyJobs(inputJobs), 4));
    }
}