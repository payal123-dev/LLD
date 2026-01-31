package CompositeDesignPattern;

public class ArithmethicExpression implements Expression {

    Operation operation;
    Expression firstExpression;
    Expression SecondExpression;


    public ArithmethicExpression(Operation operation, Expression firstExpression, Expression secondExpression) {
        this.operation = operation;
        this.firstExpression = firstExpression;
        SecondExpression = secondExpression;
    }

    @Override
    public int evaluate() {
        int ans=0;
        switch(operation)
        {
            case ADD:{
                ans=firstExpression.evaluate()+SecondExpression.evaluate();
                break;
            }
            case SUBTRACT:
            {
                ans=firstExpression.evaluate()-SecondExpression.evaluate();
                break;
            }
            case DIVIDE:
            {
               ans=firstExpression.evaluate()/SecondExpression.evaluate();
                break;
            }
            case MULTIPLY:
            {
                ans=firstExpression.evaluate()*SecondExpression.evaluate();
                break;
            }
        }

        return ans;
    }
}
