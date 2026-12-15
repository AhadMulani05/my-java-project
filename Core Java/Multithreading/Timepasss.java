public class Timepasss {

    public static void main(String[] args) {

        String lock1 = "Lock A";
        String lock2 = "Lock B";

        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 1 acquired Lock A");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (lock2) {
                    System.out.println("Thread 1 acquired Lock B");
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 2 acquired Lock B");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                synchronized (lock2) {
                    System.out.println("Thread 2 acquired Lock A");
                }
            }
        });

        t1.start();
        t2.start();
    }
}