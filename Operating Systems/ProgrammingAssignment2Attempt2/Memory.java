import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Memory{
    List<Blocks> memoryBlocks = new LinkedList();
    List<Job> jobs = new LinkedList();
    //fixed allocation
    public Memory(List<Job> jobs, List<Blocks> blocks ){
        this.memoryBlocks = blocks;
        this.jobs = jobs;
    }
    //dynamic allocation
    public Memory(List<Job> jobs, int size){

    }

    public void firstFit(){

    }
    
    public void worstFit(){

    }

    public void nextFit(){

    }
    
    public void bestFit(Blocks block){
        int bestFit = 0;
        for(Job i : jobs){           
            if (bestFit < i.getJobSize() && i.getJobSize() <= block.getSize()){
                bestFit = i.getJobID();
            }

        }
        block.addJob(jobs.get(bestFit));
        System.out.println("adding " + jobs.get(bestFit).getJobID()+ " of size " );
    }
}