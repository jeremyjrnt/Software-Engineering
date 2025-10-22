public class IllegalReleaseAttempt extends IllegalMonitorStateException{

    /** The IllegalReleaseAttempt constructor which takes
     * a string as a parameter in order to print it
     * by calling the super method.
     * @param message is the message we want to print*/
    public IllegalReleaseAttempt(String message) {
        super(message);
    }

    /** The empty IllegalReleaseAttempt constructor
     * that builds the exception.
     * */
    public IllegalReleaseAttempt() {}
}