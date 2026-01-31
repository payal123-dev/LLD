package DecoratorDesignPattern;

public class Item1 extends Product {


    public Item1(String name, ProductType type, double price) {
        super(name, type, price);
    }

    @Override
    public double getPrice() {
        return price;
    }
}
