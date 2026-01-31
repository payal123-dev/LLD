package Entity;

public class Item {

    String name;
    int price;
    int itemCode;

    public Item(String name, int price, int itemCode) {
        this.name = name;
        this.price = price;
        this.itemCode = itemCode;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getItemCode() {
        return itemCode;
    }
}
