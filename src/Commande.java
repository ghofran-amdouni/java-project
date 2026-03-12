public abstract  class Commande {
    String numero;
    double montant;
    public Commande(String numero,double montant){
        this.numero=numero;
        this.montant=montant;
    }

    public abstract double calculerTotal();
    public void afficher(){
        System.out.println("numero"+numero+"montant"+montant);
    }

}

