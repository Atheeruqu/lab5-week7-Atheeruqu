public class SynchronizedThreads {

    public static void main(String args[]) throws InterruptedException {
        Counter counter = new Counter();
        int numThreads = 20;
        int numAdds = 15;
        for (int i = 0; i < numThreads; i++) {
            new Thread(new Incrementer(counter, numAdds, i + 1)).start();
        }
        Thread.sleep(1000);
        int expectedCount = numThreads * numAdds;
        int actualCount = counter.getCount();
        if (actualCount != expectedCount) {
            System.out.println(
                    "Thread interference! Counter is " + actualCount + " but should be " + expectedCount + ".");
        } else {
            System.out.println("No thread interference detected. Counter is " + actualCount + ".");
        }
    }

    static class Incrementer implements Runnable {
        private final Counter counter;
        private final int numIncrements;
        private final String name;

        public Incrementer(Counter counter, int numIncrements, int index) {
            this.name = "Thread " + index;
            this.counter = counter;
            this.numIncrements = numIncrements;
        }

        public void run() {
            for (int i = 0; i < numIncrements; i++) {
                counter.increment(name);
            }
        }
    }

    static class Counter {
        private int count = 0;

        public synchronized void increment(String name) {
            int currCount = count;
            System.out.println("Shared counter incremented by " + name + ".");
            count = currCount + 1;
        }

        public int getCount() {
            return count;
        }
    }
}