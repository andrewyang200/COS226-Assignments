import edu.princeton.cs.algs4.StdOut;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item> {
    // pointer to first node in linked list
    private Node first;
    // pointer to last node in linked list
    private Node last;
    // counter that keeps track of how many items are in deque
    private int numNodes;

    // private node class used to implement linked list data structure
    private class Node {
        // stores the item of the current node
        Item item;
        // tracks the next node in the linked list
        Node next;
        // tracks the previous node in the linked list
        Node previous;
    }

    // construct an empty deque
    public Deque() {
        first = null;
        last = null;
        numNodes = 0;
    }

    // is the deque empty?
    public boolean isEmpty() {
        if (numNodes == 0) return true;
        return false;
    }

    // return the number of items on the deque
    public int size() {
        return numNodes;
    }

    // add the item to the front
    public void addFirst(Item item) {
        if (item == null) throw new IllegalArgumentException("");
        Node oldFirst = first;
        first = new Node();
        first.item = item;
        first.previous = null;

        if (oldFirst == null) {
            last = first;
        }
        else {
            oldFirst.previous = first;
        }

        first.next = oldFirst;
        numNodes++;
    }

    // add the item to the back
    public void addLast(Item item) {
        if (item == null) throw new IllegalArgumentException("");
        Node oldLast = last;
        last = new Node();
        last.item = item;
        last.next = null;

        if (oldLast == null) {
            first = last;
        }
        else {
            oldLast.next = last;
        }

        last.previous = oldLast;
        numNodes++;
    }

    // remove and return the item from the front
    public Item removeFirst() {
        if (isEmpty()) throw new NoSuchElementException("");
        Item item = first.item;
        first = first.next;
        if (first == null) {
            last = null;
        }
        else {
            first.previous = null;
        }
        numNodes--;
        return item;
    }

    // remove and return the item from the back
    public Item removeLast() {
        if (isEmpty()) throw new NoSuchElementException("");
        Item item = last.item;
        last = last.previous;
        if (last == null) {
            first = null;
        }
        else {
            last.next = null;
        }
        numNodes--;
        return item;
    }

    // return an iterator over items in order from front to back
    // code is adapted from slide 33 of lecture advanced java
    public Iterator<Item> iterator() {
        return new LinkedIterator();
    }

    // private iterator class to iterate through deque
    // code is adapted from slide 33 of lecture advanced java
    private class LinkedIterator implements Iterator<Item> {
        // first node in the linked list
        private Node current = first;

        // checks to see if traversal is done or not
        public boolean hasNext() {
            return current != null;
        }

        // iterates to next item in deque
        public Item next() {
            if (current == null) throw new NoSuchElementException("");
            Item item = current.item;
            current = current.next;
            return item;
        }
    }

    // unit testing (required)
    public static void main(String[] args) {
        Deque<Integer> deque = new Deque<>();
        StdOut.println(deque.isEmpty());
        StdOut.println("size = " + deque.size());
        deque.addFirst(1);
        StdOut.println(deque.removeFirst());
        deque.addFirst(1);
        deque.addFirst(1);
        deque.addLast(1);
        StdOut.println("size = " + deque.size());
        StdOut.println(deque.removeLast());
        StdOut.println(deque.removeLast());
        StdOut.println(deque.removeLast());
        StdOut.println(deque.removeLast());

        StdOut.println("size = " + deque.size());

        Iterator<Integer> iterable = deque.iterator();

        for (int i = 0; i < deque.size(); i++) {
            iterable.next();
        }
    }

}
