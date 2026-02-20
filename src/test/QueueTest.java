package test;

import queue_adt.ArrayBoundedQueue;
import queue_adt.QueueInterface;
import queue_adt.QueueOverflowException;
import queue_adt.QueueUnderflowException;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Queue Tests ---");

        // 1. Create a queue with a small max capacity (e.g., 3) so it's easy to test
        // Note: This assumes your ArrayBoundedQueue has a constructor that takes an integer
        QueueInterface<String> myQueue = new ArrayBoundedQueue<String>(3);

        // 2. Test Enqueue (Adding items)
        System.out.println("\n[1] Adding items to the queue...");
        myQueue.enqueue("Alice");
        myQueue.enqueue("Bob");
        myQueue.enqueue("Charlie");
        System.out.println("Is the queue full now? " + myQueue.isFull()); // This should print 'true'

        // 3. Test QueueOverflowException
        System.out.println("\n[2] Testing QueueOverflowException...");
        try {
            System.out.println("Attempting to add 'David' to a full queue...");
            myQueue.enqueue("David"); // This is where the queue should break!
            System.out.println("If you see this, your exception did NOT work.");
        } catch (QueueOverflowException e) {
            System.out.println("Success! Caught Exception: " + e.getMessage());
        }

        // 4. Test Dequeue (Removing items)
        // Queues are First-In-First-Out (FIFO), so Alice should come out first.
        System.out.println("\n[3] Removing items from the queue...");
        System.out.println("Removed: " + myQueue.dequeue()); // Should be Alice
        System.out.println("Removed: " + myQueue.dequeue()); // Should be Bob
        System.out.println("Removed: " + myQueue.dequeue()); // Should be Charlie
        System.out.println("Is the queue empty now? " + myQueue.isEmpty()); // This should print 'true'

        // 5. Test QueueUnderflowException
        System.out.println("\n[4] Testing QueueUnderflowException...");
        try {
            System.out.println("Attempting to remove from an empty queue...");
            myQueue.dequeue(); // This is where the queue should break!
            System.out.println("If you see this, your exception did NOT work.");
        } catch (QueueUnderflowException e) {
            System.out.println("Success! Caught Exception: " + e.getMessage());
        }

        System.out.println("\n--- Tests Complete ---");
    }
}