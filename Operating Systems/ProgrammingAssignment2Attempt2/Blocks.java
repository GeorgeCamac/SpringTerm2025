public class Blocks {
    int size;
    int blockID;
    int occupied;
    Job currentJob;
    private int start;
    public Blocks(int id, int size) {
        this.blockID = id;
        this.size = size;
    }
    
 
    public Blocks(Blocks other) {
        this.size = other.size;
        this.blockID = other.blockID;
        this.occupied = 0;
        this.currentJob = null;
    }
    public Blocks(int id, int size, int start) {
        this.blockID = id;
        this.size = size;
        this.start = start;
        this.occupied = 0;
        this.currentJob = null;
    }
    
    public int getSize() {
        return this.size;
    }
    public Job getJob() {
        return currentJob;
    }
    public void addJob(Job job) {
        if (job == null) {
            // Clear the block if no job is provided
            currentJob = null;
            occupied = 0;
            return;
        }
        occupied = job.getJobDuration();
        currentJob = job;
    }
    public int getID() {
        return blockID;
    }
    public void incrementTime() {
        occupied--;
    }
    public Boolean isOccupied() {
        return occupied > 0;
    }
    public int getStart() {
        return this.start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public void setSize(int newSize) {
        this.size = newSize;
    }
}
