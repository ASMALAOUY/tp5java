package tp6exercice4;

class Tache implements Runnable {

    public void run() {
        for (int i = 0; i < 20; i++) {

            try {
                Thread.sleep((int) (Math.random() * 200));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(Thread.currentThread().getName());
    }
}
