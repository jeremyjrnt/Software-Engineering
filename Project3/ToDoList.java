import java.util.Date;
import java.util.Iterator;

public class ToDoList implements Cloneable, TaskIterable{
    private NodeTask head;
    private NodeTask orderHead;
    private NodeTask tail;
    private Date dateCondition;

    /** The ToDoList constructor
     * sets all his characteristics being null
     */
    public ToDoList(){
        this.head = null;
        this.dateCondition = null;
        this.tail = null;
        this.orderHead = null;
    }


    /** The getHead function
     * @return the first task of the current TodoList
     */
    public NodeTask getHead(){
        return this.head;
    }

    /** The setScanningDueDate function
     * @param newDate the maximum date of the Task we want to set,
     * null if we want without this condition*/
    @Override
    public void setScanningDueDate(Date newDate) {
        this.dateCondition = newDate;
    }

    /** The iterator function
     * to iterate on all the element
     * @return an iterator of tasks*/
    @Override
    public Iterator<Task> iterator() {
        return new ToDoListIterator(this.orderHead,this.dateCondition);
    }

    /** The toString function
     * to convert into string the ToDoList
     * @return the into string ToDolist*/
    @Override
    public String toString(){
        String string = "[";
        NodeTask task = this.head;
        while (task !=null){
            string = string+"("+task.getTask().toString()+"), ";
            task = task.getNext();
        }
        if (string.length()>1){
            string = string.substring(0,string.length()-2);
        }
        return string+"]";
    }

    /** The hashCode function
     * to create a unique hashcode for the same ToDoList
     * without relevance of the order
     * @return the unique hashcode*/
    @Override
    public int hashCode(){
        int res = 1;
        NodeTask task = this.head;
        while(task != null){
            res = res + task.getTask().hashCode();
            task = task.getNext();
        }
        return res;
    }


    /** The equals function
     * to verify if a ToDoList are equals
     * if they have all the same characteristics
     * @param object other to compare with
     * @return boolean true or false*/
    @Override
    public boolean equals(Object object){
        if (object==null)
            return false;
        ToDoList toDoList = (ToDoList)object;
        NodeTask firstTask = this.orderHead;
        NodeTask secondTask = toDoList.orderHead;
        while(firstTask != null && secondTask !=null){
            if (!firstTask.getTask().equals(secondTask.getTask())){
                return false;
            }
            firstTask = firstTask.getOrderNext();
            secondTask = secondTask.getOrderNext();
        }
        return firstTask == null && secondTask == null;
    }

    /** The resetTodoList function to reset at null all
     * the toDoList proprieties*/
    public void resetTodoList(){
        this.orderHead =  null;
        this.tail =null;
        this.head = null;
    }

    /** The addTask function to add Task to the ToDoList
     * Create a node with task and search and initialise the next, we point to the
     * next Task we added, and nextOrder, the next Task according the date
     * @param task the task we want to add
     * @throws TaskAlreadyExistsException if the task is already in the ToDoList*/
    public void addTask(Task task){
        NodeTask actualTask = this.orderHead;
        if (actualTask !=null){
            while (actualTask.getOrderNext()!=null){
                if (actualTask.getTask().getDescription().equals(task.getDescription())){
                    throw new TaskAlreadyExistsException();
                }
                actualTask = actualTask.getOrderNext();
            }

            task.listOfTodo = new ListOfTodo(this,task.listOfTodo);

            actualTask = this.orderHead;
            while(actualTask.getOrderNext() != null){
            if (!actualTask.getOrderNext().getTask().before(task))
                break;
            actualTask = actualTask.getOrderNext();
        }
            NodeTask nodeTask = new NodeTask (task);
            if (!this.orderHead.getTask().before(task)){
                nodeTask.setNextOrder(this.orderHead);
                this.orderHead = nodeTask;
            }
            else {
            nodeTask.setNextOrder(actualTask.getOrderNext());
            actualTask.setNextOrder(nodeTask);
            }
            this.tail.setNext(nodeTask);
            this.tail = nodeTask;
        }
        else {
            NodeTask nodeTask = new NodeTask (task);
            this.orderHead = nodeTask;
            this.head = nodeTask;
            this.tail = nodeTask;
        }
    }

    /** The clone function
     * @return a deep copy of the current ToDoList*/
    @Override
    public ToDoList clone(){

        try {
            ToDoList cloneToDoList = (ToDoList) super.clone();
            cloneToDoList.resetTodoList();
            cloneToDoList.dateCondition = null;
            NodeTask task = this.head;
            while(task != null){
                Task newTask = task.getTask().clone();
                cloneToDoList.addTask(newTask);
                task = task.getNext();
            }
            return cloneToDoList;
        }
        catch (Exception e){
            return null;
        }
    }
}

