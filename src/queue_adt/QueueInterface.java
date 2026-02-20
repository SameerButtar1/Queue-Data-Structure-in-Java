package queue_adt;

public interface QueueInterface<T> {

    public void enqueue(T element) throws QueueOverflowException;
    public T dequeue() throws QueueUnderflowException;
    public boolean isEmpty();
    public boolean isFull();

    int size();

}
