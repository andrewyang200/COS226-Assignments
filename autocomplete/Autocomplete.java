import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;
import java.util.Comparator;

public class Autocomplete {

    private Term[] sortedTerm; // stores an array of sorted terms

    // Initializes the data structure from the given array of terms.
    public Autocomplete(Term[] terms) {
        // checks for invalid arguments
        if (terms == null) {
            throw new IllegalArgumentException("");
        }

        for (int i = 0; i < terms.length; i++) {
            if (terms[i] == null) {
                throw new IllegalArgumentException("");
            }
        }

        // creates new array to sort so that instance array is not changed
        sortedTerm = new Term[terms.length];
        for (int i = 0; i < terms.length; i++) {
            sortedTerm[i] = terms[i];
        }
        Arrays.sort(sortedTerm);
    }

    // Returns all terms that start with the given prefix,
    // in descending order of weight.
    public Term[] allMatches(String prefix) {
        // checks for invalid arguments
        if (prefix == null) {
            throw new IllegalArgumentException("");
        }

        Term key = new Term(prefix, 0);

        // finds the index of the first and last occurrence of a prefix
        int firstIndex = BinarySearchDeluxe.
                firstIndexOf(sortedTerm, key, Term.byPrefixOrder(prefix.length()));
        int lastIndex = BinarySearchDeluxe.
                lastIndexOf(sortedTerm, key, Term.byPrefixOrder(prefix.length()));

        Term[] result;

        // edge case 1: no occurrences of the prefix
        if (firstIndex == -1 && lastIndex == -1) {
            result = new Term[0];
        }
        // edge case 2: only one occurrence of the prefix
        else if (firstIndex == lastIndex) {
            result = new Term[1];
            result[0] = sortedTerm[firstIndex];
        }
        else {
            result = new Term[lastIndex - firstIndex + 1];
            for (int i = 0; i < result.length; i++) {
                result[i] = sortedTerm[firstIndex + i];
            }
            Comparator<Term> comparator = Term.byReverseWeightOrder();
            Arrays.sort(result, comparator);
        }

        return result;
    }

    // Returns the number of terms that start with the given prefix.
    public int numberOfMatches(String prefix) {
        // checks for invalid arguments
        if (prefix == null) {
            throw new IllegalArgumentException("");
        }

        Term key = new Term(prefix, 0);

        // finds the index of the first and last occurrence of a prefix
        int firstIndex = BinarySearchDeluxe.
                firstIndexOf(sortedTerm, key, Term.byPrefixOrder(prefix.length()));
        int lastIndex = BinarySearchDeluxe.
                lastIndexOf(sortedTerm, key, Term.byPrefixOrder(prefix.length()));

        // edge case: no occurrences of the prefix
        if (firstIndex == -1 && lastIndex == -1) return 0;
        else return lastIndex - firstIndex + 1;
    }

    // unit testing (required)
    public static void main(String[] args) {
        // code referenced from Autocomplete assignment page
        // read in the terms from a file
        String filename = args[0];
        In in = new In(filename);
        int n = in.readInt();
        Term[] terms = new Term[n];
        for (int i = 0; i < n; i++) {
            long weight = in.readLong();           // read the next weight
            in.readChar();                         // scan past the tab
            String query = in.readLine();          // read the next query
            terms[i] = new Term(query, weight);    // construct the term
        }

        // read in queries from standard input and print the top k matching terms
        int k = Integer.parseInt(args[1]);
        Autocomplete autocomplete = new Autocomplete(terms);
        while (StdIn.hasNextLine()) {
            String prefix = StdIn.readLine();
            Term[] results = autocomplete.allMatches(prefix);
            StdOut.printf("%d matches\n", autocomplete.numberOfMatches(prefix));
            for (int i = 0; i < Math.min(k, results.length); i++)
                StdOut.println(results[i]);
        }
    }
}
