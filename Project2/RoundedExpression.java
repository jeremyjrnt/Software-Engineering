public class RoundedExpression extends Expression {

    /** The Constructor of "RoundedExpression", computes the new rounded value and creates the new string.
     *
     * @param number1 The first Expression we want to round.
     * @param number2 the number of digits of the decimal.
     * */
    public RoundedExpression(Expression number1 , int number2) {
        this.literalExpression = number1.toString();
        this.divisionByZero = number1.divisionByZero;
        this.value = Math.round(number1.getValue() * Math.pow(10.0,number2)) / Math.pow(10,number2);
    }
}