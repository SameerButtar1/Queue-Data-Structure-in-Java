package queue_adt;

public class QueueUnderflowException extends RuntimeException {

    public QueueUnderflowException(String message) {
        super(message);
    }

     public QueueUnderflowException() {
        super();
    }
}
