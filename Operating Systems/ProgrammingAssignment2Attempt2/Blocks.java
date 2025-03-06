public class Blocks {
    int size;
    int id;
    int occupied;
    int jobID;
    public Blocks( int id, int size){
        this.id = id;
        this.size = size;
    }

    public int getSize(){
        return this.size;
    }
    
    public void addJob(Job job){
        occupied = job.getJobDuration();
        jobID = job.getJobID();
    }
    public void buildBlocks(){

    }
}
