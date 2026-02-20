package queue_adt;

public class QueueOverflowException extends RuntimeException {
    public QueueOverflowException(String message) {
        super(message);
    }

    public QueueOverflowException() {
        super();
    }
}
