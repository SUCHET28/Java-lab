class Product {
    int productCode;
    String name;
    double price;
    int quantity;

    Product(int code, String name, double price, int quantity) {
        productCode = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateStockValue() {
        return price * quantity;
    }

    void display() {
        System.out.println("Product Code: " + productCode);
        System.out.println("Product Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Stock Value: Rs. "
                           + calculateStockValue());
        System.out.println();
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000, 10);
        Product p2 = new Product(102, "Mouse", 500, 3);
        Product p3 = new Product(103, "Keyboard", 1000, 15);

        Product[] products = {p1, p2, p3};

        System.out.println("PRODUCT INVENTORY");

        for (Product p : products) {
            p.display();
        }

        int stockLevel = 5;

        System.out.println("Products Below Stock Level "
                           + stockLevel + ":");

        for (Product p : products) {
            if (p.quantity < stockLevel) {
                System.out.println(p.name);
            }
        }
    }
}