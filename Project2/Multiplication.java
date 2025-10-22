public class Multiplication extends Expression {

    /** The Constructor of "Multiplication", computes the new value and create the new string.
     *
     * @param number1 The first Expression we want to multiply.
     * @param number2 The second Expression we want to multiply.
     * */
    public Multiplication(Expression number1 , Expression number2) {
        this.literalExpression = "(" + number1.toString() + " * " + number2.toString() + ")";
        this.divisionByZero = number1.divisionByZero && number2.divisionByZero;
        this.value = number1.getValue() * number2.getValue();
    }
}
