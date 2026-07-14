package src.main.multithreading.revision;

import java.util.concurrent.atomic.AtomicInteger;

public class VolatileAndAtomic {

    public static void main(String[] args) {
        SharedObject sharedObject = new SharedObject();

        /*Thread writer = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            sharedObject.setFlagTrue();
        });

        Thread reader = new Thread(() -> {
            sharedObject.getIfFlagTrue();
        });*/

        Thread writer = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedObject.increment();
            }


        });

        Thread reader = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedObject.increment();
            }
        });

        writer.start();
        reader.start();

        try {
            writer.join();
            reader.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("counter = " + sharedObject.getCounter());

    }
}

class SharedObject {

    private AtomicInteger counter = new AtomicInteger(0);

    private volatile boolean flag = false;

    public void increment(){
        counter.incrementAndGet();
    }

    public int getCounter(){
        return counter.get();
    }

    public void getIfFlagTrue() {

        while(!flag) {

        }
        System.out.println("Flag is now true");
    }

    public void setFlagTrue() {
        this.flag = true;
        System.out.println("Flag set to true by writer thread!");
    }
}