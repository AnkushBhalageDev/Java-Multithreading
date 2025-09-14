package Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnFairLock {
    private final Lock lock= new ReentrantLock();
//    private final Lock lock= new ReentrantLock(true); // provide fairness, shall give chance to each thread by passing value true

    public void accessResponse(){
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName()+" acquired by lock");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }finally {
            System.out.println(Thread.currentThread().getName()+" release the lock");
            lock.unlock();

        }
    }

}
