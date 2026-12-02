package tp5ex5;

public class Compte {
    private int solde = 200;

    public void retirer(int montant) {
        solde -= montant;
    }

    public int getSolde() {
        return solde;
    }
}
