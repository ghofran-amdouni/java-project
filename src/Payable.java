public interface Payable {
    void payer(double montant);
    public default void displayInfo(){//methode concréte
        System.out.println("c'est une méthode concréte dans une interface");

    }
    public static void display(){//méthode concréte
        System.out.println("c'est une méthode concréte dans une interface");

    }
}
