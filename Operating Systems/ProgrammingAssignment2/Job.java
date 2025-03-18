class Job {
    int id;
    int size;
    int duration; // Duration after which the job will be deallocated
    int initialDuration;
    public Job(int id, int size, int duration) {
        this.id = id;
        this.size = size;
        this.initialDuration = duration;
        this.duration = duration;
    }

    public void resetDuration(){
        this.duration = initialDuration;
    }
}