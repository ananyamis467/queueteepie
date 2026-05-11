package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTeesTest {

    private QueueTees queue;
    private Puppy puppy;
    private Kitty kitty;
    private PygmyMarmoset marmoset;

    // Capture stdout so we can assert on printed messages
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        queue   = new QueueTees(3);
        puppy   = new Puppy();
        kitty   = new Kitty();
        marmoset = new PygmyMarmoset();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // ---------------------------------------------------------------
    // size()
    // ---------------------------------------------------------------

    @Test
    void testInitialSizeIsZero() {
        assertEquals(0, queue.size());
    }

    @Test
    void testSizeIncreasesOnEnqueue() {
        queue.enqueue(puppy);
        assertEquals(1, queue.size());

        queue.enqueue(kitty);
        assertEquals(2, queue.size());

        queue.enqueue(marmoset);
        assertEquals(3, queue.size());
    }

    @Test
    void testSizeDecreasesOnDequeue() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        queue.dequeue();
        assertEquals(2, queue.size());

        queue.dequeue();
        assertEquals(1, queue.size());

        queue.dequeue();
        assertEquals(0, queue.size());
    }

    // ---------------------------------------------------------------
    // enqueue()
    // ---------------------------------------------------------------

    @Test
    void testEnqueueSingleItem() {
        queue.enqueue(puppy);
        assertEquals(1, queue.size());
    }

    @Test
    void testEnqueueUpToMaxCapacity() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);
        assertEquals(3, queue.size());
    }

    @Test
    void testEnqueueWhenFullPrintsMessage() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        outContent.reset(); // clear previous output
        queue.enqueue(new Puppy());

        String output = outContent.toString();
        assertTrue(output.toLowerCase().contains("full"),
                "Expected a 'full' message but got: " + output);
    }

    @Test
    void testEnqueueWhenFullQueueUnchanged() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        queue.enqueue(new Puppy()); // should be rejected
        assertEquals(3, queue.size());
    }

    // ---------------------------------------------------------------
    // dequeue()
    // ---------------------------------------------------------------

    @Test
    void testDequeueReturnsFifoOrder() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        assertSame(puppy,    queue.dequeue(), "First dequeue should return puppy");
        assertSame(kitty,    queue.dequeue(), "Second dequeue should return kitty");
        assertSame(marmoset, queue.dequeue(), "Third dequeue should return marmoset");
    }

    @Test
    void testDequeueFromEmptyQueueReturnsNull() {
        assertNull(queue.dequeue());
    }

    @Test
    void testDequeueFromEmptyQueuePrintsMessage() {
        queue.dequeue();
        String output = outContent.toString();
        assertFalse(output.isBlank(),
                "Expected an 'empty queue' message but got nothing");
    }

    @Test
    void testDequeueLastItemLeavesEmptyQueue() {
        queue.enqueue(puppy);
        queue.dequeue();
        assertEquals(0, queue.size());
    }

    // ---------------------------------------------------------------
    // Round-trip / edge cases
    // ---------------------------------------------------------------

    @Test
    void testEnqueueAfterDequeue() {
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        queue.dequeue(); // removes puppy, freeing one slot
        queue.enqueue(new Puppy()); // should succeed
        assertEquals(3, queue.size());
    }

    @Test
    void testQueueOfSizeOne() {
        QueueTees tiny = new QueueTees(1);
        tiny.enqueue(puppy);
        assertEquals(1, tiny.size());

        outContent.reset();
        tiny.enqueue(kitty);
        String output = outContent.toString();
        assertTrue(output.toLowerCase().contains("full"));
        assertEquals(1, tiny.size());
    }

    @ParameterizedTest(name = "Queue of capacity {0} accepts exactly that many items")
    void testVariousMaxSizes(int capacity) {
        QueueTees q = new QueueTees(capacity);
        for (int i = 0; i < capacity; i++) {
            q.enqueue(new Puppy());
        }
        assertEquals(capacity, q.size());

        outContent.reset();
        q.enqueue(new Puppy()); // one over capacity
        assertTrue(outContent.toString().toLowerCase().contains("full"));
        assertEquals(capacity, q.size());
    }

    // Cutie interface contract
    @Test
    void testPuppyDescription() {
        assertNotNull(puppy.description());
        assertFalse(puppy.description().isBlank());
    }

    @Test
    void testPuppyCutenessRating() {
        assertTrue(puppy.cutenessRating() >= 1 && puppy.cutenessRating() <= 10);
    }

    @Test
    void testKittyDescription() {
        assertNotNull(kitty.description());
        assertFalse(kitty.description().isBlank());
    }

    @Test
    void testKittyCutenessRating() {
        assertTrue(kitty.cutenessRating() >= 1 && kitty.cutenessRating() <= 10);
    }

    @Test
    void testMarmosetDescription() {
        assertNotNull(marmoset.description());
        assertFalse(marmoset.description().isBlank());
    }

    @Test
    void testMarmosetCutenessRating() {
        assertTrue(marmoset.cutenessRating() >= 1 && marmoset.cutenessRating() <= 10);
    }
}
