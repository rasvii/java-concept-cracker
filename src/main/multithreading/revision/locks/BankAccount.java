package src.main.multithreading.revision.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private int balance = 1000;

    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw");

        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if(balance >= amount){
                    try {
                        System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " completed withdrawal");
                    }
                    catch (InterruptedException ignored) {
                        Thread.currentThread().interrupt();
                    }
                    finally {
                        lock.unlock();
                    }

                }
                else {
                    System.out.println(Thread.currentThread().getName() + " insufficient balance");
                }
            }
            else {
                System.out.println(Thread.currentThread().getName() + " could not acquire lock.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }


    public void outerMethod() {
        lock.lock();

        try {
            System.out.println("outer method");
            innerMethod();
        }
        finally {
            lock.unlock();
        }
    }

    public void innerMethod(){
        lock.lock();

        try{
            System.out.println("inner method");
        }
        finally {
            lock.unlock();
        }
    }
    /*public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw");
        if(balance >= amount){
            System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");

            try {
                Thread.sleep(5000);
            }
            catch (InterruptedException ex) {

            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " completed withdrawal");
        }
        else {
            System.out.println(Thread.currentThread().getName() + " insufficient balance");

        }
    }*/
}
