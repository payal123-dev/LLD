package DecoratorDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    List<Product> productList;

    public ShoppingCart() {
        this.productList = new ArrayList<>();
    }

    public void addToCart(Product product)
    {
        Product productWithEligbleDiscount= new TypeCouponDecorator(new percentageCouponDecorator(product,20),10);
        productList.add(productWithEligbleDiscount);
    }

    public double getTotalPrice()
    {
        int totalPrice=0;
        for(Product product:productList)
        {
            totalPrice+=product.getPrice();
        }
        return totalPrice;
    }



}
