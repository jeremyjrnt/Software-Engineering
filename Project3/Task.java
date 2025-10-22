import java.util.Date;

public class Task implements Cloneable{
    private String description;
    private Date date;
    public ListOfTodo listOfTodo;


    /** The constructor of Task
     * Create a Task with a description and a date
     * @param description the description of the task we want to create
     * @param date the date of the task we want to create
     */
    public Task(String description, Date date) {
        this.description =  description;
        this.date = date;
        this.listOfTodo = null;
    }

    /** The getDescription function
     * @return the description of the current task
     */
    public String getDescription(){
        return this.description;
    }

    /** The setDueDate function
     * sets a date of the current task
     * and re-organize
     * @param date The new date of the current task
     */
    public void setDueDate(Date date){
        this.date = date;
        ListOfTodo listTodo = this.listOfTodo;
        while (listTodo != null){
            ToDoList temp = listTodo.getNodeToDo().clone();
            listTodo.getNodeToDo().resetTodoList();
            NodeTask nodeTask = temp.getHead();
            while (nodeTask!=null){
                listTodo.getNodeToDo().addTask(nodeTask.getTask());
                nodeTask = nodeTask.getNext();
            }
            listTodo = listOfTodo.getPrevious();
        }
    }

    /** The getDueDate function
     * @return the date of the current task
     */
    public Date getDueDate(){
        return this.date;
    }


    /** The clone function
     * @return a deep copy of the current Task*/
    @Override
    public Task clone() {

        try {
            return (Task) super.clone();}

        catch (Exception e){
            return null;
        }
    }

    /** The equals function
     * checks if both of the tasks have the same description and date
     * @param task is the other task to compare with
     * @return boolean true if they are equals
     * and false if they are not*/
    public boolean equals(Task task){
        if (task == null)
            return false;
        if (this.description.equals(task.description) && this.date.equals(task.date)){
            return true;
        }
        return false;
    }


    /** The before function
     * @param task other task to compare with
     * @return boolean true if before or false*/
    public boolean before(Task task){
        if (this.date.before(task.date)){
            return true;
        }
        if (this.date.after(task.date)){
            return false;
        }
        return this.description.compareTo(task.description) < 0;
    }

    /** The hashCode function
     * to create a unique hashcode a same task
     * @return the hashcode*/
    @Override
    public int hashCode(){
        int res = 1;
        int numAlea = 28;
        res = res*numAlea + this.description.hashCode();
        res = res*numAlea + this.date.hashCode();
        return res;
    }


    /** The toString function
     * @return into string the current task*/
    @Override
    public String toString(){
        int day = this.date.getDate();
        int month =this.date.getMonth()+1;
        String stringDay;
        String stringMonth;
        if (day<10) {
            stringDay = "0"+Integer.toString(day);
        }
        else{
            stringDay = Integer.toString(day);
        }
        if (month<10) {
            stringMonth = "0"+Integer.toString(month);
        }
        else{
            stringMonth = Integer.toString(month);
        }
        return this.description+", "+stringDay+"."+stringMonth+"."+(this.date.getYear()+1900);
    }


}
