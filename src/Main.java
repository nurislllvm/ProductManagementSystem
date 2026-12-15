public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(320000.0);

        products[1] = new Product("Office Desk", "Furniture", 65000.0);

        products[2] = new Product();
        products[2].setName("Mechanical Keyboard");
        products[2].setCategory("Accessories");
        products[2].setPrice(42000.0);

        products[3] = new Product("Coffee Machine", "Appliances", 150000.0);

        products[4] = new Product("Desk Lamp", "Lighting", 12500.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====\n");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
