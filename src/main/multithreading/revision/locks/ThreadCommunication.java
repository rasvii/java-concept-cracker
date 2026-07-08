package src.main.multithreading.revision.locks;

class SharedResource {
    private int data;

    private boolean hasData;

    public synchronized void produce(int value){
        while(hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        data = value;
        hasData = true;
        System.out.println("Produced " + value);
        notify();
    }

    public synchronized void consume(){
        while(!hasData) {
            try{
                wait();
            }
            catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }

        hasData = false;
        System.out.println("Consumed " + data);
        notify();
    }
}


class Producer implements Runnable {
    private SharedResource sharedResource;

    public Producer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }


    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.produce(i);

        }
    }
}

class Consumer implements Runnable {
    private SharedResource sharedResource;

    public Consumer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.consume();

        }
    }
}

public class ThreadCommunication {

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Thread producerThread = new Thread(new Producer(sharedResource), "Thread1");
        Thread consumerThread = new Thread(new Consumer(sharedResource), "Thread2");

        producerThread.start();
        consumerThread.start();
    }
}
