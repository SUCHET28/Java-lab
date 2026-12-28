class Payment {

    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    // Method to be overridden
    void executePayment() {
        System.out.println("Processing Payment");
    }

    // Method overloading
    void executePayment(String transactionId) {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: Rs. " + amount);
    }
}

class CardPayment extends Payment {

    CardPayment(double amount) {
        super(amount);
    }

    @Override
    void executePayment() {
        System.out.println("Card Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}

class UPIPayment extends Payment {

    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void executePayment() {
        System.out.println("UPI Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}

class NetBankingPayment extends Payment {

    NetBankingPayment(double amount) {
        super(amount);
    }

    @Override
    void executePayment() {
        System.out.println("Net Banking Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}

public class PaymentProcessing {

    public static void main(String[] args) {

        Payment p1 = new CardPayment(5000);
        Payment p2 = new UPIPayment(2000);
        Payment p3 = new NetBankingPayment(3000);

        System.out.println("PAYMENT PROCESSING SYSTEM");

        System.out.println("\n1. Card Payment");
        p1.executePayment();
        p1.executePayment("CARD101");

        System.out.println("\n2. UPI Payment");
        p2.executePayment();
        p2.executePayment("UPI102");

        System.out.println("\n3. Net Banking Payment");
        p3.executePayment();
        p3.executePayment("NET103");
    }
}