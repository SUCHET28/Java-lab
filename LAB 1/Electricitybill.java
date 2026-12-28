class Consumer {
    int consumerNo;
    String name;
    int previousReading, currentReading;
    double billAmount;

    Consumer(int no, String name, int prev, int curr) {
        consumerNo = no;
        this.name = name;
        previousReading = prev;
        currentReading = curr;
    }

    void calculateBill() {
        int units = currentReading - previousReading;

        if (units <= 100)
            billAmount = units * 1.5;
        else if (units <= 200)
            billAmount = 100 * 1.5 + (units - 100) * 2.5;
        else
            billAmount = 100 * 1.5 + 100 * 2.5
                       + (units - 200) * 4.0;
    }

    void display() {
        System.out.println("\nConsumer Number: " + consumerNo);
        System.out.println("Consumer Name: " + name);
        System.out.println("Units Consumed: "
                           + (currentReading - previousReading));
        System.out.println("Bill Amount: Rs. " + billAmount);
    }

    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, "Arun", 1000, 1080);
        Consumer c2 = new Consumer(102, "Rahul", 2000, 2150);
        Consumer c3 = new Consumer(103, "Priya", 3000, 3250);

        c1.calculateBill();
        c2.calculateBill();
        c3.calculateBill();

        c1.display();
        c2.display();
        c3.display();
    }
}