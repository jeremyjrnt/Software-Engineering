public class Subtraction extends Expression {

    /** The Constructor of "Subtraction", computes the new value and create the new string.
     *
     * @param number1 The first Expression we want to subtract.
     * @param number2 The second Expression we subtract it by.
     * */
    public Subtraction(Expression number1 ,Expression number2){
        this.value = number1.getValue() - number2.getValue();
        this.divisionByZero = number1.divisionByZero && number2.divisionByZero;
        this.literalExpression = "(" + number1.toString() + " - " + number2.toString() + ")";
    }
}