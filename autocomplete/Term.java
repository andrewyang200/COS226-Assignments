import edu.princeton.cs.algs4.StdOut;

import java.util.Comparator;

public class Term implements Comparable<Term> {

    private String query; // stores query string

    private long weight; // stores associated non-negative weight

    // Initializes a term with the given query string and weight.
    public Term(String query, long weight) {
        if (query == null) {
            throw new IllegalArgumentException("");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("");
        }
        this.query = query;
        this.weight = weight;
    }

    // Compares the two terms in descending order by weight.
    public static Comparator<Term> byReverseWeightOrder() {
        return new ByReverseWeightOrder();
    }

    // Compares the two terms by their weights
    private static class ByReverseWeightOrder implements Comparator<Term> {
        public int compare(Term o1, Term o2) {
            return Long.compare(o2.weight, o1.weight);
        }
    }

    // Compares the two terms in lexicographic order,
    // but using only the first r characters of each query.
    public static Comparator<Term> byPrefixOrder(int r) {
        if (r < 0) {
            throw new IllegalArgumentException("");
        }
        return new ByPrefixOrder(r);
    }

    // compares the two terms in lexicographic order of their query string
    private static class ByPrefixOrder implements Comparator<Term> {

        // stores the number of the first r characters
        private int r;

        // creates an instance of the Comparator object
        public ByPrefixOrder(int r) {
            this.r = r;
        }

        public int compare(Term o1, Term o2) {
            String q1 = o1.query;
            String q2 = o2.query;

            // determine the max number of iterations, which is the min value
            // of r, q1.length, and q2.length
            int minLength = Math.min(q1.length(), q2.length());
            int maxIndex = Math.min(r, minLength);

            for (int i = 0; i < maxIndex; i++) {
                if (q1.charAt(i) != q2.charAt(i)) {
                    return q1.charAt(i) - q2.charAt(i);
                }
            }

            if (q1.length() >= r && q2.length() >= r) {
                return 0;
            }
            return Integer.compare(q1.length(), q2.length());


        }
    }

    // Compares the two terms in lexicographic order by query.
    public int compareTo(Term that) {
        return this.query.compareTo(that.query);
    }

    // Returns a string representation of this term in the following format:
    // the weight, followed by a tab, followed by the query.
    public String toString() {
        return weight + "\t" + query;
    }

    // unit testing (required)
    public static void main(String[] args) {
        Term cat = new Term("cat", 0);
        Term d = new Term("d", 1);
        Term dog1 = new Term("dog", 2);
        Term dog2 = new Term("dog", 3);
        Term dogcatcher = new Term("dogcatcher", 3);
        Term dogg = new Term("dogg", 4);

        Comparator<Term> prefixComparator = byPrefixOrder(3);

        StdOut.println(prefixComparator.compare(cat, dog1)); // return neg
        StdOut.println(prefixComparator.compare(dog1, dogcatcher)); // return 0
        StdOut.println(prefixComparator.compare(d, dog1)); // return neg
        StdOut.println(prefixComparator.compare(dog1, d)); // return pos
        StdOut.println(prefixComparator.compare(dogg, dogcatcher)); // return 0

        Comparator<Term> prefixComparator1 = byPrefixOrder(10);
        StdOut.println(prefixComparator1.compare(d, dog1)); // return -1
        StdOut.println(prefixComparator1.compare(dog1, dog2)); // return 0

        Comparator<Term> weightComparator = byReverseWeightOrder();
        StdOut.println(weightComparator.compare(cat, dog1)); // return 1
        StdOut.println(cat.compareTo(dog1)); // return -1
        StdOut.println(cat.toString());
    }

}
