class Partition {
    int startAddress;
    int size;
    boolean isFree;
    Job job;
    //the partition constructor, the partition is meant to represent a block of memory
    public Partition(int startAddress, int size) {
        this.startAddress = startAddress;
        this.size = size;       //tells you the total amount of storage for this block
        this.isFree = true;     //tells you if you have any jobs currently in this block
        this.job = null;        //
    }
}