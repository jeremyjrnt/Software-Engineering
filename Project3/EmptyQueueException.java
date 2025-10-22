public class EmptyQueueException extends RuntimeException {
    /** The EmptyQueueException constructor
     * prints an error message if the queue is empty
     * @param msg is the message we want to print*/
    public EmptyQueueException(String msg) {
        super(msg);
    }
    /** The EmptyQueueException constructor
     * print Error : The Queue is empty! if the queue is empty
     * */
    public EmptyQueueException() {
        super("Error : The Queue is empty!");
    }
}
