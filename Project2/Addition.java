public class Addition extends Expression {

    /** The Constructor of "Addition", compute the new value and create the new string.
     *
     * @param number1 The first Expression we want to sum.
     * @param number2 The second Expression we want to sum.
     * */
    public Addition(Expression number1, Expression number2) {
        this.value = number1.getValue() + number2.getValue();
        this.divisionByZero = number1.divisionByZero && number2.divisionByZero;
        this.literalExpression = "(" + number1.toString() + " + " + number2.toString() + ")";
    }
}
