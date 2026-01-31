package DecoratorDesignPattern;

public class Item3 extends Product{

    public Item3(String name, ProductType type, double price) {
        super(name, type, price);
    }

    @Override
    public double getPrice() {
        return price;
    }
}
