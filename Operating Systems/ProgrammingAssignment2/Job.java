class Job {
    int id;
    int size;
    int duration; // Duration after which the job will be deallocated

    public Job(int id, int size, int duration) {
        this.id = id;
        this.size = size;
        this.duration = duration;
    }
}