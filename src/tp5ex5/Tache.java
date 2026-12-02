package tp5ex5;

public class Tache implements Runnable {

    private Compte compte;

    public Tache(Compte compte) {
        this.compte = compte;
    }

    public void effectuerRetrait(int montant) {
        String nom = Thread.currentThread().getName();

        System.out.println(nom + " veut retirer " + montant + " DH");

        if (compte.getSolde() >= montant) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            compte.retirer(montant);

            System.out.println(nom + " a effectué le retrait de "
                    + montant + " DH");

            System.out.println("Solde restant : "
                    + compte.getSolde() + " DH");
        } else {
            System.out.println(nom + " : Solde insuffisant !");
        }
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            effectuerRetrait(20);
        }
    }
}