public class IntegerLiteral extends Literal {

    /** The Constructor of "IntegerLiteral", checks if the number is an integer.
     *
     * @param number gets the number to set in Expression format.
     * */
    public IntegerLiteral(Number number) {
        super(number.intValue());
    }
}
