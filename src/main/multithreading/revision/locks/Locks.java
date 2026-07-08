package src.main.multithreading.revision.locks;

public class Locks {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Runnable task = new Runnable() {
            @Override
            public void run() {
//                account.withdraw(50);
                account.outerMethod();
            }
        };

        //lambda expression
        Runnable lambda = () -> {
            account.withdraw(50);
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
