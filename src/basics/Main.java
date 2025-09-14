package basics;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("hello world");
        // see which thread is running
        System.out.println(Thread.currentThread().getName());


        // calling thread from world implemented using Thread class
        World world= new World(); // thread state is NEW( Thread created but not started)
        world.start(); // thread state is RUNNABLE ( Ready to run and is waiting for CPU time )

        //calling thread from worldrunnable implemented using runnable interface
        Thread t1= new Thread(new WorldRunnable());
        t1.start();

// main thread
        for(; ;){
//            System.out.println("Hello");
            System.out.println(Thread.currentThread().getName());
        }


    }
}