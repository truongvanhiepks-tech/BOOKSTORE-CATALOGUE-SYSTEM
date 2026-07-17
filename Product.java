import java.util.Scanner;
abstract class Product {
    protected String id, name;
    protected double price;
    protected int quantity;

    public Product(String id, String name, double price, int quantity) {
        this.id = id; this.name = name; this.price = price; this.quantity = quantity;
    }

    public abstract void hienThiThongTin();
}
