interface payment {

    void pay(double amount);
}

// credit card payment
class CreditCard implements payment {
    @Override

    public void pay(double amount) {
        System.out.println("paid $" + amount + "using credit card.");

    }    
}

// cash payment
class Cash implements payment {
    @Override
    public void pay(double amount) {
        System.out.println("paid $" + amount + " using cash.");
    }
}

public class paymentSystem {
    public static void main(String[] args) {
        payment payment1 = new CreditCard();
        payment payment2 = new Cash();

        payment1.pay(100.0);
        payment2.pay(50.0);
    }
}