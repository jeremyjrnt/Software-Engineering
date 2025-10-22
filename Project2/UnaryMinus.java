public class UnaryMinus extends Expression {
    private static final int UNARY_MINUS = -1;

    /** The Constructor of "UnaryMinus", computes the new value and creates the new string.
     *
     * @param number1 The Expression we want to reset by multiplying it by -1.
     * */
    public UnaryMinus(Expression number1){
        this.value = (number1.evaluate() * UNARY_MINUS);
        this.literalExpression = "(-" + number1.toString() + ")";
    }
}