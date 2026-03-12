//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String[] args){
       Commande c1=new CommandeExpress("1000",10.5);
       System.out.println(c1.calculerTotal());
       CommandeExpress p1=new CommandeExpress("5n",2);
       p1.payer(11.2);

   }



}
