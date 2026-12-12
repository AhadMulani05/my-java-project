class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class CreatThreadUsingRunnable {
    public static void main(String[] args) {
        MyTask task = new MyTask();

        Thread t1 = new Thread(task);

        t1.start();
    }
}
