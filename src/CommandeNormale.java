public class CommandeNormale  extends Commande implements Payable{
    public CommandeNormale(String numero, double montant){
        super(numero, montant);
    }

    @Override
    public double calculerTotal() {
        return 0;
    }

    @Override
    public void payer(double montant){
        System.out.println("payement commande normale"+montant+"dt");
    }
}
