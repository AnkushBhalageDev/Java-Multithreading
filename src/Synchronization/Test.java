package Synchronization;

public class Test {
    public static void main(String[] args)  {
        Counter counter= new Counter();
        MyThread t1= new MyThread(counter);
        MyThread t2= new MyThread(counter);

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Final count"+counter.getCount());
        // output is not 2000 exactly everytime because counter is getting shared

        // added synchronized keyword explicitly in in method defination

        // insted of adding in method defination I can use sunchronized (this){ count++;}
    }

}
