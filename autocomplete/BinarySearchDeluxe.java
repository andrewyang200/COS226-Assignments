import edu.princeton.cs.algs4.StdOut;

import java.util.Comparator;

public class BinarySearchDeluxe {
    // Returns the index of the first key in the sorted array a[]
    // that is equal to the search key, or -1 if no such key.
    public static <Key> int firstIndexOf(Key[] a, Key key,
                                         Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null) {
            throw new IllegalArgumentException("");
        }
        // referenced code from Elementary Sort lecture, slide 37
        int lo = 0;
        int hi = a.length - 1;
        int target = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int compare = comparator.compare(key, a[mid]);

            if (compare < 0) hi = mid - 1;
            else if (compare > 0) lo = mid + 1;
            else {
                hi = mid - 1;
                target = mid;
            }
        }
        return target;
    }

    // Returns the index of the last key in the sorted array a[]
    // that is equal to the search key, or -1 if no such key.
    public static <Key> int lastIndexOf(Key[] a, Key key, Comparator<Key> comparator) {
        if (a == null || key == null || comparator == null) {
            throw new IllegalArgumentException("");
        }
        // referenced code from Elementary Sort lecture, slide 37
        int lo = 0;
        int hi = a.length - 1;
        int target = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            int compare = comparator.compare(key, a[mid]);

            if (compare < 0) hi = mid - 1;
            else if (compare > 0) lo = mid + 1;
            else {
                lo = mid + 1;
                target = mid;
            }
        }
        return target;
    }

    // unit testing (required)
    public static void main(String[] args) {

        // referenced code from FAQ of Autocomplete assignment page
        String[] a = { "A", "A", "C", "G", "G", "T" };
        String[] b = { "A", "A", "A", "A", "A", "A" };
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        int index1 = BinarySearchDeluxe.firstIndexOf(a, "G", comparator);
        StdOut.println(index1);
        int index2 = BinarySearchDeluxe.lastIndexOf(a, "G", comparator);
        StdOut.println(index2);
        int firstIndex = BinarySearchDeluxe.firstIndexOf(b, "A", comparator);
        StdOut.println(firstIndex);
        int lastIndex = BinarySearchDeluxe.lastIndexOf(b, "A", comparator);
        StdOut.println(lastIndex);

    }
}
