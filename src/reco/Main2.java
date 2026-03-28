package reco;

public class Main2 {
    public static void main(String[] args) throws InterruptedException {
        RecoMain rec = new RecoMain();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                rec.cout();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                rec.cout();
            }
        });
        t1.start();
        t2.start();

        t1.join();


        System.out.println(rec.getCont());
    }
}
