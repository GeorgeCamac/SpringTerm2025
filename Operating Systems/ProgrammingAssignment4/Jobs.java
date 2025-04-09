
class Job {
    int id, arrivalTime, runTime, remainingTime, startTime = -1, finishTime;
    //constructor
    public Job(int id, int arrival, int runTime) {
        this.id = id;
        this.arrivalTime = arrival;
        this.runTime = runTime;
        this.remainingTime = runTime;
    }
        //getter method for waiting time
    public int getWaitingTime() {
        return getTurnaroundTime() - runTime;
    }
        //getter for turnaround time 
    public int getTurnaroundTime() {
        return finishTime - arrivalTime;
    }
}

