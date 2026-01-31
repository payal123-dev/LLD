package DecoratorDesignPattern;

public class Item2 extends Product{


    public Item2(String name, ProductType type, double price) {
        super(name, type, price);
    }

    @Override
    public double getPrice() {
        return price;
    }
}
