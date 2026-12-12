public class Practice {
    public static void main(String[] args) {
        Runnable downloadTask = () -> {
            for(int i=1; i<=5; i++) {
                System.out.println("Downloading: " + i);
            }
        };

        Runnable emailTask = () -> {
            for(int i=1; i<=5; i++) {
                System.out.println("Sending email: " + i);
            }
        };

        Thread t1 = new Thread(downloadTask);
        Thread t2 = new Thread(emailTask);

        t1.start();
        t2.start();
    }
}