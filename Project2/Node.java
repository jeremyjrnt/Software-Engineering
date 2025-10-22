public class Node<E> {
    private E value;
    private Node<E> next;
    /** The Constructor of Node, create "Object" with class and pointer to the next object.
     * @param value The object of the node
     * @param next pointer to the next object*/
    public Node(E value, Node<E> next) {
        this.value = value;
        this.next = next;
    }

    public Node(E value) { this(value, null); }

    /** The "getValue" function.
     * @return value of the Node*/
    public E getValue() { return value; }

    /** The "getNext" function.
     * @return the next of the Node*/
    public Node<E> getNext() { return next; }

    /** The "setValue" function.
     * @param value The new value of the Node*/
    public void setValue(E value) { this.value = value; }

    /** The "setNext" function.
     * @param next The new next of the Node*/
    public void setNext(Node<E> next) { this.next = next; }
}
