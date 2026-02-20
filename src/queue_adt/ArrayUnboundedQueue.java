package queue_adt;

public class ArrayUnboundedQueue<T> implements QueueInterface<T> {
    protected final int DEFCAP =100;
    protected T[] elements;
    protected int origCap;
    protected int numElements = 0 ;
    protected int front = 0;
    protected int rear;

    public ArrayUnboundedQueue() {
        elements = (T[]) new Object[DEFCAP];
        rear = DEFCAP -1 ;
        origCap = DEFCAP;
    }

    public ArrayUnboundedQueue(int origCap) {
        elements = (T[]) new Object[origCap];
        rear = origCap -1;
        this.origCap = origCap;
    }

    private void enlarge()
    {
        T[] larger = (T[]) new Object[origCap + elements.length];
        int currSmaller = front;

        for (int currLarger=0 ; currLarger < larger.length ; currLarger++)

            {
            larger[currLarger] = elements[currSmaller];
            currSmaller =  (currSmaller + 1) % elements.length;
            }

        elements = larger;
        front = 0;
        rear = numElements - 1 ;
    }

    public void enqueue(T element)
    {
        if ( numElements == elements.length )
        {
            enlarge();
        }
        rear = (rear + 1) % elements.length;
        elements[rear] = element;
        numElements++;
    }

    public boolean isFull()
    {
        return false;
    }
    public int size() {
        return numElements; // Or whatever variable you use to track size in this class
    }
    public T dequeue() {
        if (isEmpty()) {
            throw new QueueUnderflowException("Dequeue attempted on empty queue");
        } else {
            T toReturn = elements[front];
            elements[front] = null;
            front = (front + 1) % elements.length;
            numElements--;
            return toReturn;
        }
    }

    public boolean isEmpty() {
        return (numElements == 0);
    }
}
