package org.example;

import java.util.ArrayList;

public class QueueTees {

    private ArrayList<Cutie> queue;
    private int maxSize;

    public QueueTees(int maxSize) {
        this.maxSize = maxSize;
        this.queue = new ArrayList<>(maxSize);
    }

    //add a Cutie to the back of the queue
    public void enqueue(Cutie cutie) {
        if (queue.size() >= maxSize) {
            System.out.println("Queue is full! Could not enqueue: " + cutie.description());
            return;
        }
        queue.add(cutie);
        System.out.println("Enqueued: " + cutie.description() + " (cuteness: " + cutie.cutenessRating() + "/10)");
    }

    // Remove and return the Cutie at the front of the queue
    public Cutie dequeue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty! Nothing to dequeue.");
            return null;
        }
        Cutie removed = queue.remove(0);
        System.out.println("Dequeued: " + removed.description() + " (cuteness: " + removed.cutenessRating() + "/10)");
        return removed;
    }

    // Return current number of elements in the queue
    public int size() {
        return queue.size();
    }
}
