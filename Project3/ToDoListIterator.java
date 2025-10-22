import java.util.Date;
import java.util.Iterator;

public class ToDoListIterator implements Iterator<Task>, Cloneable {


    private NodeTask currentTask;
    private Date dateCondition;


    /** The ToDoListIterator constructor
     * @param headTask the first Task of the ToDoList we set
     * @param dateCondition the date condition, null if not a condition*/
    public ToDoListIterator(NodeTask headTask,Date dateCondition){
        this.currentTask = headTask;
        this.dateCondition = dateCondition;
    }

    /** The hasNext function
     * @return boolean if the ToDoList have a Task after*/
    @Override
    public boolean hasNext() {
        if (this.currentTask==null){
            return false;
        }
        else if (this.dateCondition==null) {
            return true;
        } else if (this.dateCondition.before(this.currentTask.getTask().getDueDate())) {
            return false;
        }
        return true;
    }

    /** The next function
     * @return the next Task in the current ToDoList*/
    @Override
    public Task next() {
        NodeTask task = this.currentTask;
        this.currentTask = this.currentTask.getOrderNext();
        return task.getTask();
    }
}
