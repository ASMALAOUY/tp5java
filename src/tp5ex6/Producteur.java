package tp5ex6;

public class Producteur implements Runnable {

    private BufferCirc buffer;
    private int val;

    public Producteur(BufferCirc b) {
        buffer = b;
        val = 0;
    }

    public void run() {
        while (true) {
            buffer.depose(val);

            System.out.println(
                Thread.currentThread().getName()
                + " a déposé " + val
            );

            val++;

            try {
                Thread.sleep((int)(Math.random() * 1000));
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}