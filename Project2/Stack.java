public class Stack<E> {
    private Node<E> head;
    private int number;

    /** The Constructor of Stack, initialize the stack with head null and the number of object empty.*/
    public Stack() {
        number=0;
        head = null; }

    /** The "getNumber" function.
     * @return the number of element in the stack*/
    public int getNumber() {
        return number;
    }

    /** The "push" function. implement the number of element in the stack, and change the head
     * @param item The item we add in the stack*/
    public void push(E item) {
        Node<E> newHead = new Node<>(item);
        newHead.setNext(head);
        head = newHead;
        number++;
    }

    /** The "pop" function, exit the head's node of the stack, and reduce the number of elements.
     * @return head of the stack, before we exit*/
    public E pop() {
        if (head == null) {
            return null;
        }
        E item = head.getValue();
        head = head.getNext();
        number--;
        return item;
    }

    /** The "peek" function.
     * @return head of the stack*/
    public E peek() {
        if (head == null) {
            return null;
        }
        return head.getValue();
    }
    /** The "isEmpty" function.
     * @return true is the stack is empty, false otherwise*/
    public boolean isEmpty() {
        return head == null;
    }
}