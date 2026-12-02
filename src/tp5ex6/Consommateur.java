package tp5ex6;

public class Consommateur implements Runnable {

    private BufferCirc buffer;

    public Consommateur(BufferCirc b) {
        buffer = b;
    }

    public void run() {
        while (true) {
            Object val = buffer.preleve();

            System.out.println(
                Thread.currentThread().getName()
                + " a prélevé " + val
            );

            try {
                Thread.sleep((int)(Math.random() * 1000));
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}