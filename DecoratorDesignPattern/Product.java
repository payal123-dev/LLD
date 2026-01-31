package DecoratorDesignPattern;

public abstract class Product {

    String name;
    ProductType type;
    double price;

    public Product(String name, ProductType type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public abstract double getPrice();

    public String getName() {
        return name;
    }

    public ProductType getType() {
        return type;
    }
}
