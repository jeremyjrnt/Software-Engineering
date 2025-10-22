public class NodeTask {
    private Task task;
    private NodeTask nextOrder;
    private NodeTask next;

    /** The constructor of theNodeTask
     * sets the next NodeTask as null
     * sets the nextOrder NodeTask as null
     * @param task is the task we set
     */
    public NodeTask (Task task) {
        this.task = task;
        this.next = null;
        this.nextOrder = null;
    }

    /** The getTask function
     * @return the task of the current node
     */
    public Task getTask(){
        return this.task;
    }


    /** The setNextOrder function
     * @param task is the task we set of the current node
     */
    public void setNextOrder(NodeTask task) {
        this.nextOrder = task;
    }

    /** The setNextOrder function
     * @param nextTask is the next Task we set of the current node
     */
    public void setNext(NodeTask nextTask) {
        this.next = nextTask;
    }

    /** The getNext function
     * @return the next node of the current node
     */
    public NodeTask getNext() {
        return this.next;
    }

    /** The getOrderNext function of theNodeTask
     * @return the nextOrder node of the current node
     */
    public NodeTask getOrderNext() {
        return this.nextOrder;
    }
}

