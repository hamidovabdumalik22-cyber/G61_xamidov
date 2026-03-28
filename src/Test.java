import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Test {
    static Lock lock = new ReentrantLock();
    static Condition con = lock.newCondition();
    static boolean ready = false;
    static boolean available = false;

    public static void main(String[] args) {
        /*Thread t1= new Thread(()->{
            lock.lock();
            try {
                while (!ready){
                    System.out.println("kutish....");
                    con.await();
                }
            }catch (Exception e){
            }finally {
                lock.unlock();
            }
        });
        Thread t2= new Thread(()->{
           lock.lock();
           try {
               ready=true;
               con.signal();
               System.out.println("signal keti......");
           }finally {
               lock.unlock();
           }
        });
        t1.start();
        t2.start();*/

    }
}
