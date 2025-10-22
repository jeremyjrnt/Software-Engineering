import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListQueue <E extends Cloneable> implements Queue<E> {

    public static class Node<E>{
        private E element;
        private Node<E> next;

        /** The Node constructor
         * sets the generic element
         * sets the next node to be null
         * @param element is the generic element
         * we set to the node while creating it*/
        Node(E element) {
            this.element = element;
            this.next = null;
        }

        /** The setElement function
         * sets the element to the node
         * @param element is the generic element we set*/
        public void setElement(E element) {
            this.element = element;
        }

        /** The setNext function
         * sets the next of the current node
         * @param next is the next node we set*/
        public void setNext(Node<E> next) {
            this.next = next;
        }

        /** The getElement function
         * gets the element of the current node
         * @return the current element
         * */
        public E getElement() {
            return element;
        }

        /** The getNext function
         * gets the next node of the current node
         * @return the next node
         * */
        public Node<E> getNext() {
            return next;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    /** The setHead function
     * sets the head of the queue
     * @param head is the generic node
     * we set as the queue*/
    public void setHead(Node<E> head) {
        this.head = head;
    }

    /** The setTail function
     * sets the tail of the queue
     * @param tail is the generic node
     * we set as the queue*/
    public void setTail(Node<E> tail) {
        this.tail = tail;
    }

    /** The getHead function
     * @return the current head of the queue
     * */
    public Node<E> getHead() {
        return head;
    }

    /** The getTail function
     * @return the current tail of the queue
     * */
    public Node<E> getTail() {
        return tail;
    }

    /** The LinkedListQueue constructor
     * sets the head a null element
     * sets the tail a null element
     * sets an empty queue*/
    public  LinkedListQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /** The enqueue function
     * sets a new node in the queue
     * and enters it at the tail
     * @param element is the element
     * of the node we put in the queue*/
    @Override
    public void enqueue(E element) {
        Node<E> node = new Node<E>(element);
        if (!(getTail() == null))
            tail.setNext(node);
        tail = node;
        if (getHead() == null)
            setHead(node);
        this.size++;
    }

    /** The dequeue function
     * gets the head of the tail and picks it up
     * sets the new head to be the next after the current head
     * @return the element of head node
     * @throws EmptyQueueException if the Queue is empty
     * */
    @Override
    public E dequeue() throws EmptyQueueException{
        if (this.isEmpty())
            throw new EmptyQueueException();
        E element = getHead().getElement();
        setHead(getHead().getNext());
        if (getHead() == null)
            setTail(null);
        this.size--;
        return element;
    }

    /** The peek function
     * @return the element of head node
     * @throws EmptyQueueException if the Queue is empty
     * */
    @Override
    public E peek() throws EmptyQueueException {
        if (this.isEmpty())
            throw new EmptyQueueException();
        return getHead().getElement();
    }

    /** The size function
     * @return the size of the queue
     * */
    @Override
    public int size() {
        return this.size;
    }

    /** The isEmpty function
     * @return true if the queue is empty
     * false if the queue isn't empty
     * */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /** The clone function
     * @return a deep copy of the current LinkedListQueue
     * */
    @Override
    public LinkedListQueue<E> clone() {
        try {
            LinkedListQueue<E> linkedListQueueClone = (LinkedListQueue<E>) super.clone();
            linkedListQueueClone.setHead(null);
            linkedListQueueClone.setTail(null);
            linkedListQueueClone.size=0;

            Node<E> current = this.getHead();
            Method methodClone = current.getElement().getClass().getMethod("clone");
            while(current!=null){
                E element = (E) methodClone.invoke(current.getElement());
                linkedListQueueClone.enqueue(element);
                current = current.getNext();
            }
            return linkedListQueueClone;
        }
        catch (Exception e){
            return null;
        }
    }

    public class QueueIterator<E> implements Iterator<E> {
        private Node<E> nextItem;

        /** The getNextItem function
         * @return the next node
         * */
        public Node<E> getNextItem() {
            return nextItem;
        }

        /** The setNextItem function
         * @param nextItem is the next generic node to set
         * */
        public void setNextItem(Node<E> nextItem) {
            this.nextItem = nextItem;
        }

        /** The QueueIterator constructor
         * @param nextItem is the generic node
         * we set to be the next item*/
        public QueueIterator(Node<E> nextItem){
            this.setNextItem(nextItem);
        }

        /** The hasNext function
         * @return true if the queue has a next element
         * false if the queue hasn't a next element*/
        @Override
        public boolean hasNext() {
            return getNextItem()!=null;
        }

        /** The next function
         * @return the next generic object of the queue
         * @throws NoSuchElementException if does not have a next element*/
        @Override
        public E next() {
            if (!hasNext())
                throw new NoSuchElementException();
            E element = getNextItem().getElement();
            setNextItem(getNextItem().getNext());
            return element;
        }
    }

    /** The iterator constructor
     * @return a QueueIterator to be a LinkedListQueue iterator
     * */
    @Override
    public QueueIterator<E> iterator() {
        return new QueueIterator<>(getHead());
    }
}
