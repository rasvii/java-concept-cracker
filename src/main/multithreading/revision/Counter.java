package src.main.multithreading.revision;

public class Counter implements Runnable{

    private int count = 0;

    @Override
    public void run(){
        for(int i = 0; i < 1000; i++) {
            increaseCount();
        }
    }

    public synchronized void increaseCount(){
//        synchronized (this) {
            count++;
//        }
    }

    public int getCount(){
        return count;
    }
}
