package reco;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RecoMain {
    Lock lock = new ReentrantLock();
    int cont = 0;

   /* public void cout() {
        synchronized (this) {

            cont++;
        }
    }*/

    public void cout() {
       lock.lock();
        cont++;
        lock.unlock();
    }

    public int getCont() {
        return cont;
    }
}
