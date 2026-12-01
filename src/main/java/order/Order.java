package order;

public class Order {
    private Long id;
    private double amount;

    public Order(Long id, double amount) {
        this.id = id;
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
}
