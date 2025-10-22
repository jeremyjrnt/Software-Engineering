public class ListOfTodo {
    private ToDoList nodeToDo;
    private ListOfTodo previous;

    /** The constructor of ListOfTodo
     * @param nodeToDo is the ToDoList we set
     * @param previous is the ListOfTodo we set
     */
    public ListOfTodo(ToDoList nodeToDo, ListOfTodo previous){
        this.nodeToDo = nodeToDo;
        this.previous = previous;
    }

    /** The getNodeToDo function
     * @return the ToDoList of the current node
     */
    public ToDoList getNodeToDo() {
        return this.nodeToDo;
    }

    /** The getPrevious function
     * @return the previous ListOfTodo of the current ListOfTodo
     */
    public ListOfTodo getPrevious(){
        return this.previous;
    }
}
