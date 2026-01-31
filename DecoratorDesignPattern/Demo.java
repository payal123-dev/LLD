package DecoratorDesignPattern;

public class Demo {

    public static void main(String[] args) {
        Product p1=new Item1("FAN",ProductType.ELECTRONICS,1500);
        Product p2=new Item2("Shirt",ProductType.CLOTHES,1200);
        Product p3=new Item2("Omega3-Tabs",ProductType.PHARMACY,250);

        ShoppingCart shoppingCart=new ShoppingCart();
        shoppingCart.addToCart(p1);
        shoppingCart.addToCart(p2);
        shoppingCart.addToCart(p3);

        System.out.println("\n===>>> Total Price after discount: " + shoppingCart.getTotalPrice());
    }
}
