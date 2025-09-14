package Synchronization;

public class Counter {
    private int count;

    public void increament(){
        count++;
    }
//    public  int getCount(){
//        return count;
//    }
    // the above method is not getting used by multiple threads so output can be inconsistent
    // synchronized keyword locks the shared resource
public synchronized int getCount(){
    return count;
}

}
