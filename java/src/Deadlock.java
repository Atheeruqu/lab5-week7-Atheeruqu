public class Deadlock {
    static class Friend {
        private final String name;

        public Friend(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        /**
         * (a) What objects get locked?
         * The objects being locked are the Friend instances (alphonse and gaston).
         * * (b) Exact deadlock sequence:
         * Thread 1 locks Alphonse and waits for Gaston's lock.
         * Thread 2 locks Gaston and waits for Alphonse's lock.
         * Since both are waiting for each other, a deadlock occurs.
         */
        public void bow(Friend bower) {
            // Fix: Use lock ordering based on alphabetical names
            Friend first = (this.name.compareTo(bower.getName()) < 0) ? this : bower;
            Friend second = (this.name.compareTo(bower.getName()) < 0) ? bower : this;

            synchronized (first) {
                synchronized (second) {
                    System.out.format("%s: %s has bowed to me!%n", this.name, bower.getName());
                    bower.bowBack(this);
                }
            }
        }

        public void bowBack(Friend bower) {
            System.out.format("%s: %s has bowed back to me!%n", this.name, bower.getName());
        }
    }

    public static void main(String[] args) {
        final Friend alphonse = new Friend("Alphonse");
        final Friend gaston = new Friend("Gaston");

        new Thread(new Runnable() {
            public void run() {
                alphonse.bow(gaston);
            }
        }).start();

        new Thread(new Runnable() {
            public void run() {
                gaston.bow(alphonse);
            }
        }).start();
    }
}