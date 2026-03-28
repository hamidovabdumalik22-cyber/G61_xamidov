import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
       /* AtomicInteger count = new AtomicInteger();
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                count.incrementAndGet();
            }
        });
        thread.start();
        thread1.start();
        thread.join();
        thread1.join();
        System.out.println(count.get());*/
       /* AtomicInteger count = new AtomicInteger(10);
        boolean success = count.compareAndSet(100, 200);
        System.out.println(success);
        System.out.println(count.get());*/




    }
}