public class Division extends Expression {

    /** The Constructor of "Division", compute the new value and create the new string.
     * If number2's value is 0, it means we divide by zero.
     *
     * @param number1 The first Expression we want to divide.
     * @param number2 The second Expression we divide by.
     * */
    public Division(Expression number1, Expression number2) {
        this.divisionByZero = number1.divisionByZero && number2.divisionByZero;
        this.literalExpression = "(" + number1.toString() + " / " + number2.toString() + ")";

        if (number2.getValue() == 0)
            this.divisionByZero = true;
        else
            this.value = number1.getValue() / number2.getValue();
    }
}