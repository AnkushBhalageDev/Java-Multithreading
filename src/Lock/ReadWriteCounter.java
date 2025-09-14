package Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {
    private int count=0;
    private final ReadWriteLock lock= new ReentrantReadWriteLock();

    private final Lock readLock= lock.readLock();

    private final Lock writeLock= lock.writeLock();

    public void increament(){
        writeLock.lock();
        try {
            count++;
            Thread.sleep(50);
        }
        catch (InterruptedException e){
            throw  new RuntimeException(e);
        }
        finally {
            writeLock.unlock();
        }
    }
    public int getCount(){
        readLock.lock(); // multiple thread can acquire this lock at the same time the condition is writelock should not be acquired
        try{
            return count;
        }finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteCounter readWriteCounter= new ReadWriteCounter();

        Runnable readTask= new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<10;i++){
                    System.out.println(Thread.currentThread().getName()+" Read "+ readWriteCounter.getCount());
                }
            }
        };

        Runnable writeTask =new Runnable() {
            @Override
            public void run() {
               for(int i=0;i<10;i++){
                   readWriteCounter.increament();
                   System.out.println(Thread.currentThread().getName()+" write ");
               }
            }
        };
        Thread read= new Thread(readTask);
        Thread read1= new Thread(readTask);
        Thread write= new Thread(writeTask);

        read.start();
        write.start();
        read1.start();

        write.join();
        read1.join();
        read.join();
        System.out.println("Final counter value "+readWriteCounter.getCount());

    }
}
