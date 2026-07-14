package src.main.multithreading.revision;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CF {

    public static void main(String[] args) {
        CompletableFuture future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
                System.out.println("Worker");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            return "ok";
        });

        String result = null;

        try {
            result = future.get().toString();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main");
    }
}
