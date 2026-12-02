package tp5ex5;

public class Main {
    public static void main(String[] args) {

        Compte compte = new Compte();

        Tache Job = new Tache(compte);

        Thread P1 = new Thread(Job, "P1");
        Thread P2 = new Thread(Job, "P2");

        P1.start();
        P2.start();
    }
}