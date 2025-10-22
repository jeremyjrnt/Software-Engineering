public abstract class  Expression {

    protected double value;
    protected String literalExpression;
    protected boolean divisionByZero;

    /** The Constructor of "Expression", sets the three variables, the value in double,
     * the string of his literal Expression and if the Expression had already been divided by 0.
     * */
    public Expression() {
        this.literalExpression = "";
        this.value = 0.0;
        this.divisionByZero = false;
    }

    /** The "evaluate" function checks if a division by zero
     * had already been done. If yes, it throws a DivisionByZeroException.
     *
     * @return returns the Expression value if not.
     * */
    public double evaluate() {
        if (this.divisionByZero)
            throw new DivisionByZeroException();
        return getValue();
    }

    /** The "getValue" function.
     *
     * @return the Expression value.
     * */
    public double getValue(){
        return this.value;
    }

    /** The "toString" function.
     *
     * @return the literal Expression in string format.
     * */
  public String toString() {
      return this.literalExpression;
    }

}
