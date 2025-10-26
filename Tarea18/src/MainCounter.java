public class MainCounter {
    public static void main(String[] args) {
        Counter counter = new Counter();
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new CounterThread(counter);
            threads[i].start();
        }

        for (Thread  thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Final Counter: " + counter.getCounter());
    }
}
