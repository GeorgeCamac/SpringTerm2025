class Job {
    int id;
    int size;
    int duration;
    int initialDuration;

    public Job(int id, int size, int duration) {
        this.id = id;
        this.size = size;
        this.duration = duration;
    }

    // Copy constructor
    public Job(Job other) {
        this.id = other.id;
        this.size = other.size;
        this.duration = other.duration;
    }
    public void resetDuration() {
        this.duration = initialDuration;
    }
}