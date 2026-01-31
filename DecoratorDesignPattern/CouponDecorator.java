package DecoratorDesignPattern;

public abstract class CouponDecorator extends Product{

    Product product;
    int discountPercentage;

    public CouponDecorator(Product product,int percentage) {
        super(product.getName(),product.getType(),product.getPrice());
        this.product = product;
        this.discountPercentage=percentage;
    }








}
