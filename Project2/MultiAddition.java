public class MultiAddition extends Multi {

    /** The Constructor of MultiAddition, sum all the given numbers.
     *
     * @param number1 the first Expression we want to sum.
     * @param number2 the second Expression we compute.
     * @param number all the other Expressions to sum.
     * */
    public MultiAddition(Expression number1 , Expression number2 ,Expression... number){
        super(" + ",number1,number2,number);
    }

}