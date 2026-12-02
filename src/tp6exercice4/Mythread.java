package tp6exercice4;
class Mythread extends Thread {

    private String nom;

    public Mythread(String nom) {
        this.nom = nom;
    }

    public void run() {
        for (int i = 0; i < 20; i++) {

            
            try {
                sleep((int) (Math.random() * 200));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Puis écrit son nom
        System.out.println(nom);
    }
}


class Main {

    public static void main(String[] args) {

        // Première méthode : extends Thread
        Thread t1;
        Thread t2;
        Thread t3;

        System.out.println("== En étendant la classe Thread ==");

        t1 = new Mythread("fil1-1");
        t2 = new Mythread("fil1-2");
        t3 = new Mythread("fil1-3");

        // Lance les threads
        t1.start();
        t2.start();
        t3.start();

        // Main attend la fin des threads
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Fin d'exécution des threads-méthode1");

        // Deuxième méthode : implements Runnable
        System.out.println("== En implémentant l'interface Runnable ==");

        Tache job = new Tache();

        // Création de trois threads
        t1 = new Thread(job);
        t2 = new Thread(job);
        t3 = new Thread(job);

        // Donner un nom à chaque thread
        t1.setName("fil1-1");
        t2.setName("fil1-2");
        t3.setName("fil1-3");

        // Lance les threads
        t1.start();
        t2.start();
        t3.start();

        // Main attend la fin des threads
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Fin d'exécution des threads-méthode2");
    }
}

