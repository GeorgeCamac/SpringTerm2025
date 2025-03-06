public class Job {
    int size;
    int duration;
    int currentDuration;
    int jobID;
    public Job(int size, int duration, int jobID){
        this.size = size;
        this.duration = duration;
        this.currentDuration = duration;
        this.jobID = jobID;
    }

    public int getJobDuration(){
        return duration;
    }
    public void incrementTime(){
        currentDuration--;
    }
    public int getJobSize(){
        return size;
    }
    public int getJobID(){
        return jobID;
    }
}
