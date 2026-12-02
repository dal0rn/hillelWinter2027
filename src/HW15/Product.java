package HW15;

import java.time.LocalDate;

public class Product {
    private String type;
    private double price;
    private LocalDate dateAdded;
    private int id;

    public Product(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Product{" +
                "type='" + type + '\'' +
                ", price=" + price +
                ", discount=" + discount +
                ", id=" + id +
                '}';
    }

    private boolean discount;
    public Product(int id, String type, double price, boolean discount, LocalDate dateAdded) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.discount = discount;
        this.dateAdded = dateAdded;
    }
    public boolean isDiscount() {
        return discount;
    }
}
