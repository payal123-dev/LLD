package CompositeDesignPattern;

public class Number implements Expression{

    private int number;

    public Number(int number) {
        this.number = number;
    }

    @Override
    public int evaluate() {
        System.out.println("Number is "+number);
        return number;
    }
}
