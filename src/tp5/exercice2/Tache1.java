
package tp5.exercice2;

class Tache1 implements Runnable {

    public void run() {
        for (int i = 1; i <= 26; i++)
            System.out.println(i + " ");
    }
}

class Tache2 implements Runnable {

    public void run() {
        for (char i = 'a'; i <= 'z'; i++)
            System.out.println(i + " ");
    }
}

class Main {

    public static void main(String[] args) {

        Runnable t1 = new Tache1();
        Runnable t2 = new Tache2();

        new Thread(t1).start();
        new Thread(t2).start();
    }
}
