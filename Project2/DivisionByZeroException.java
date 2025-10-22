public class DivisionByZeroException extends RuntimeException{

    /**
     * The "DivisionByZeroException" constructor using its father's first constructor.
     */
    public DivisionByZeroException(){
        super();
    }

    /**
     * The second "DivisionByZeroException" constructor, using its father's second constructor.
     *
     * @param message, the message we want to show.
     */
    public DivisionByZeroException(String message){
        super(message);
    }

    /**
     * The third "DivisionByZeroException" constructor, using its father's third constructor.
     *
     * @param message, the message we want to show.
     * @param cause, the cause of the current exception.
     */
    public DivisionByZeroException(String message, Throwable cause){
        super(message, cause);
    }
}