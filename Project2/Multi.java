public class Multi extends Expression {

    /** The Constructor of Multi, computes all the given numbers by the given operator.
     *
     * @param operator the + or * operator by we compute all the numbers.
     * @param number1 the first Expression we compute.
     * @param number2 the second Expression we compute.
     * @param number all the other Expressions.
     * */
    public Multi(String operator, Expression number1, Expression number2, Expression... number) {
        this.value = number1.evaluate();
        this.divisionByZero = number1.divisionByZero && number2.divisionByZero;
        this.literalExpression = "(" + number1.toString();

        if(operator.equals(" * ")){
            this.value = this.value * number2.getValue();}

        if(operator.equals(" + ")){
            this.value = this.value + number2.getValue();}

        this.literalExpression = this.literalExpression + operator+number2.toString();

        for (int i=0; i<number.length; i++) {
            this.divisionByZero = this.divisionByZero && number[i].divisionByZero;

            if(operator.equals(" * ")){
            this.value = this.value * number[i].getValue();}

            if(operator.equals(" + ")){
                this.value = this.value + number[i].getValue();}

            this.literalExpression = this.literalExpression + operator+number[i].toString();
        }

        this.literalExpression = this.literalExpression+")";
    }

}