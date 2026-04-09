Programming Assignment 3: Autocomplete


/* *****************************************************************************
 *  Describe how your firstIndexOf() method in BinarySearchDeluxe.java
 *  finds the first index of a key that is equal to the search key.
 **************************************************************************** */
Most of the code is identical to the textbook version of a standard binary
search. The difference comes when the search has successfully identified a
target. At this point, you would update the target tracker variable you created
at the beginning to me whatever index mid is. And then, you could continue
to search by decrementing hi to be mid-1 until lo and hi intersect. This codes
works in the sense that target only gets updated if there is an even lower index
at which the key is found in the sorted array. This ensures that if there is a
hit, then it will be the first occurance of the key.


/* *****************************************************************************
 *  Identify which sorting algorithm (if any) that your program uses in the
 *  Autocomplete constructor and instance methods. Choose from the following
 *  options:
 *
 *    none, selection sort, insertion sort, mergesort, quicksort, heapsort
 *
 *  If you are using an optimized implementation, such as Arrays.sort(),
 *  select the principal algorithm.
 **************************************************************************** */

Autocomplete() : mergesort

allMatches() : mergesort

numberOfMatches() : none

/* *****************************************************************************
 *  How many compares (in the worst case) does each of the operations in the
 *  Autocomplete data type make, as a function of both the number of terms n
 *  and the number of matching terms m? Use Big Theta notation to simplify
 *  your answers.
 *
 *  Recall that with Big Theta notation, you should discard both the
 *  leading coefficients and lower-order terms, e.g., Theta(m^2 + m log n).
 **************************************************************************** */

Autocomplete():     Theta(  nlog(n)  )

allMatches():       Theta( mlogm + logn )

numberOfMatches():  Theta(  log(n) )




/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */

There are no known bugs and limitations.


/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */

None


/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */

 N/A
