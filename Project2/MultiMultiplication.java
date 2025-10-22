import java.io.IOException;

public class MultiMultiplication extends Multi {

    /** The Constructor of MultiMultiplication, multiply all the given numbers.
     *
     * @param number1 the first Expression we multiply.
     * @param number2 the second Expression we multiply.
     * @param number all the other Expressions we multiply.
     * */
    public MultiMultiplication(Expression number1 , Expression number2 , Expression... number) {
        super(" * ",number1,number2,number);
    }

}
