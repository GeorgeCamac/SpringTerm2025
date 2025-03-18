public class Job {
    int size;
    int duration;
    int jobID;
    boolean complete;
    boolean inMemory = false;
    
    public Job(int size, int duration, int jobID) {
        this.size = size;
        this.duration = duration;
        this.jobID = jobID;
    }
    
    // Copy constructor
    public Job(Job other) {
        this.size = other.size;
        this.duration = other.duration;
        this.jobID = other.jobID;

        this.complete = false;
        this.inMemory = false;
    }
    
    public int getJobDuration() {
        return duration;
    }
    public int getJobSize() {
        return size;
    }
    public int getJobID() {
        return jobID;
    }
    public void setComplete() {
        complete = true;
    }
    public boolean inMemory() {
        return inMemory;
    }
    public void setInMemory() {
        inMemory = true;
    }
    public boolean isComplete() {
        return complete;
    }
    public void reset() {
        inMemory = false;
        complete = false;
    }
}
