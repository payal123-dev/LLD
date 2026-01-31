package DecoratorDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class TypeCouponDecorator extends CouponDecorator{

    static List<ProductType> eligibleTypes=new ArrayList<>();

    static{
        eligibleTypes.add(ProductType.ELECTRONICS);
        eligibleTypes.add(ProductType.FURNITURE);
    }

    public TypeCouponDecorator(Product product, int percentage) {
        super(product, percentage);
    }

    @Override
    public double getPrice() {
        double price = this.product.getPrice();
        if(eligibleTypes.contains(this.product.getType()))
        {
            double priceAfterDiscount=price-(discountPercentage*price)/100;
            System.out.println("Applying specific product type coupon of " + discountPercentage + "% on " + product.getName() + ", original price : " + price + ", price after discount : " + priceAfterDiscount);
            return priceAfterDiscount;
        }
        return price;
    }
}
