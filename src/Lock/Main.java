package Lock;

public class Main {
    public static void main(String[] args) {
        BankAcount bankAcount= new BankAcount();
        //anonnimous class
        Runnable runnable= new Runnable() {
            @Override
            public void run() {
                bankAcount.withDraw(50);
            }
        };

        Thread t1= new Thread(runnable,"Thead 1");
        Thread t2= new Thread(runnable,"Thead 2");
        t1.start();
        t2.start();

    }
}
