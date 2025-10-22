public abstract class Literal extends Expression {

    /** The Constructor of "Literal", sets the two variables, the value in double
     * and the string of the literal Expression.
     *
     * @param number gets the number we want to set in Expression format.
     * */
    public Literal(Number number) {
        this.value = number.doubleValue();
        this.literalExpression = "(" + number + ")";
    }

}