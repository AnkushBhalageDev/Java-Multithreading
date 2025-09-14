package Lock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAcount {
    private int balacne=100;

    private final Lock lock= new ReentrantLock();

    public  void withDraw(int amount){
        System.out.println(Thread.currentThread().getName()+" attempting to withdraw"+amount);
        try {
            if(lock.tryLock(10000, TimeUnit.MICROSECONDS)){
                if(balacne>=amount){

                    try {
                        System.out.println(Thread.currentThread().getName()+" processing with withdrawl");
                        Thread.sleep(3000);
                        balacne-=amount;
                        System.out.println(Thread.currentThread().getName()+" completed withdrwal : "+ balacne);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }finally {
                        lock.unlock();
                    }

                }else{
                    System.out.println(Thread.currentThread().getName()+" insufficient Balance");
                }
            }else {
                System.out.println(Thread.currentThread().getName()+"could not acquire the lock , will try later ");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
