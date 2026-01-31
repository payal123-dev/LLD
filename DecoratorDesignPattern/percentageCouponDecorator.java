package DecoratorDesignPattern;

public class percentageCouponDecorator extends CouponDecorator{


    public percentageCouponDecorator(Product product,int percentage) {
        super(product,percentage);
    }

    @Override
    public double getPrice() {
        double price= product.getPrice();
        double priceAfterDiscount=price-(discountPercentage*price)/100;
        System.out.println("Applying percentage coupon of " + discountPercentage + "% on " + product.getName() + ", original price : " + price + ", price after discount : " + priceAfterDiscount);
        return priceAfterDiscount;

    }
}
