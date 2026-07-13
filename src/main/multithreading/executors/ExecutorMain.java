package src.main.multithreading.executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorMain {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            Future<?> future = executor.submit(() -> {
                long result = factorial(finalI);
                System.out.println(result);
            });
        }

        executor.shutdown();

        try {
            executor.awaitTermination(100, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Time taken = " + (System.currentTimeMillis() - start));
    }

    private static long factorial(int n) {
        try{
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        long result = 1;

        for(int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }


    // without executor

    /*public static void main(String[] args) {

        long start = System.currentTimeMillis();

        Thread[] threads = new Thread[9];

        for (int i = 1; i < 10; i++) {
            int finalI = i;
            threads[i-1] = new Thread(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println(result);
                    }
            );
            threads[i-1].start();
//            System.out.println(factorial(i));
        }

        for( Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Time taken = " + (System.currentTimeMillis() - start));
    }*/
}
