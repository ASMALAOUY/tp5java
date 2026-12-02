package tp6exercice3;


class Compteur extends Thread {

    private int count, inc, delay, Nit;

    public Compteur(int init, int inc, int delay, int Nit) {
        this.count = init;
        this.inc = inc;
        this.delay = delay;
        this.Nit = Nit;
    }

    public void run() {
        try {
            for (int i = 0; i < Nit; i++) {
                System.out.println(count + " ");
                count += inc;
                sleep(delay);
            }
        } catch (InterruptedException e) {
        }
    }
}

class Main {
    public static void main(String[] args) {

        new Compteur(0, 1, 30, 10).start();

        new Compteur(0, -1, 100, 10).start();
    }
}
