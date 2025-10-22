public class DoubleLiteral extends Literal {

    /** The Constructor of "DoubleLiteral", checks if the number is a double.
     *
     * @param number gets the number to set in Expression format
     * */
    public DoubleLiteral(Number number) {
        super(number.doubleValue());
    }
}
