public class Customer {
    String customerId;
    String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public void display() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
    }
}