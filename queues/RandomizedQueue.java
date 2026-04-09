import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {

    // array modeling queue
    private Item[] items;
    // keeps track of total items in queue
    private int n;

    // construct an empty randomized queue
    public RandomizedQueue() {
        items = (Item[]) new Object[1];
        n = 0;
    }

    // is the randomized queue empty?
    public boolean isEmpty() {
        return n == 0;
    }

    // return the number of items on the randomized queue
    public int size() {
        return n;
    }

    // add the item
    public void enqueue(Item item) {
        if (item == null) throw new IllegalArgumentException("");
        if (n == items.length) {
            resize(2 * items.length);
        }
        items[n] = item;
        n++;
    }

    // remove and return a random item
    public Item dequeue() {
        if (isEmpty()) throw new NoSuchElementException("");

        int index = StdRandom.uniformInt(0, n);
        Item item = items[index];
        items[index] = items[n - 1];
        items[n - 1] = null;
        n--;

        if (n > 0 && n == items.length / 4) {
            resize(items.length / 2);
        }

        return item;

    }

    // return a random item (but do not remove it)
    public Item sample() {
        if (isEmpty()) throw new NoSuchElementException("");
        int index = StdRandom.uniformInt(0, n);
        return items[index];

    }

    // helper method that helps resize the array
    private void resize(int capacity) {
        Item[] copy = (Item[]) new Object[capacity];
        for (int i = 0; i < n; i++) {
            copy[i] = items[i];
        }
        items = copy;
    }

    // return an independent iterator over items in random order
    // code is adapted from slide 32 of lecture advanced java
    public Iterator<Item> iterator() {
        return new ReverseRandomizedQueueIterator();
    }

    // private iterator class to reverse iterate through a randomized deque
    // code is adapted from slide 32 of lecture advanced java
    private class ReverseRandomizedQueueIterator implements Iterator<Item> {
        // keeps track of last index in queue
        private int index = n - 1;
        // stores a copy of queue
        private Item[] array;

        // creates a randomized copy of queue
        private ReverseRandomizedQueueIterator() {
            array = (Item[]) new Object[n];
            for (int i = 0; i < n; i++) {
                array[i] = items[i];
            }
            StdRandom.shuffle(array);
        }

        // checks to see if traversal is done or not
        public boolean hasNext() {
            return index >= 0;
        }

        // iterates to next item in queue
        public Item next() {
            if (!hasNext()) throw new NoSuchElementException("");
            Item item = array[index];
            index--;
            return item;
        }
    }

    // unit testing (required)
    public static void main(String[] args) {
        RandomizedQueue<Integer> queue = new RandomizedQueue<Integer>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        StdOut.println(queue.isEmpty());
        StdOut.println("size = " + queue.size());
        StdOut.println(queue.sample());
        StdOut.println(queue.dequeue());

        Iterator<Integer> iterator = queue.iterator();
        for (int i = 0; i < queue.size(); i++) {
            iterator.next();
        }


    }

}
