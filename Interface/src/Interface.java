interface Payment{
    void pay(int amount);
}

class MobileBanking implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using mobile banking Payment");
    }
}

class CardPayment implements Payment {
    public void pay (int amount) {
        System.out.println("Paid " + amount + " using bank card payment");
    }
}

public class Interface {

    public static void main(String[] args) {

        Payment p1 = new MobileBanking();
        p1.pay(500);

        Payment p2 = new CardPayment();
        p2.pay(100000);

    }

}
