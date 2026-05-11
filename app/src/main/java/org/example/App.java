package org.example;

//driver
public class App {
    public static void main(String[] args) {

        // Create a bunch of objects that conform to the Cutie interface
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        // Create a queue data structure with a max size of 3
        QueueTees queue = new QueueTees(3);

        // The size of the queue should equal zero since there are no objects in it
        System.out.println("Initial size: " + queue.size()); // 0

        System.out.println("\n--- Enqueueing cuties ---");
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        // The size of the queue should equal three
        System.out.println("\nSize after enqueueing: " + queue.size()); // 3

        // Try to enqueue when full — should print a "queue is full" message
        System.out.println("\n--- Trying to enqueue when full ---");
        queue.enqueue(new Puppy());

        System.out.println("\n--- Dequeueing cuties (FIFO order) ---");
        queue.dequeue(); // puppy
        queue.dequeue(); // kitty
        queue.dequeue(); // marmoset

        // Queue should now be empty
        System.out.println("\nFinal size: " + queue.size()); // 0

        // Try to dequeue from empty queue
        System.out.println("\n--- Trying to dequeue when empty ---");
        queue.dequeue();
    }
}
