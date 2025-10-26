public class CounterThread extends Thread {
    private Counter counter;
    public CounterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 50; i++) {
            counter.increment();
            try{
                Thread.sleep(10);
            }  catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}