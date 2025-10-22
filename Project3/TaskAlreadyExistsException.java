public class TaskAlreadyExistsException extends RuntimeException {

    /** The TaskAlreadyExistsException constructor
     * prints an error message if the task is already in the TodoList
     * use with throw
     * @param message the message we want to print*/
    public TaskAlreadyExistsException(String message){
        super(message);
    }

    /** The TaskAlreadyExistsException constructor
     * print Task Already Exists if the task is already in the TodoList
     * use with throw*/
    public TaskAlreadyExistsException() {
        super("Task Already Exists");
    }
}
