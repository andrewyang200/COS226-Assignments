Programming Assignment 2: Deques and Randomized Queues


/* *****************************************************************************
 *  Explain briefly how you implemented the randomized queue and deque.
 *  Which data structure did you choose (array, linked list, etc.)
 *  and why?
 **************************************************************************** */
Randomized queue was implemented using a resizing array data structure. If the
queue was at capacity, then the array would double in length. At the same time,
if the queue was a quarter full, then the array would scale down by half.
Additionally, to randomize dequeue, a random index of the array from [o,n) was
chosen. This insured that no null values would be returned. The reason why I
chose a resizing array was because the performance requirement specified
operations to be in constant amortized time, in which a resizing array would
satisfy.

Deque was implemented using a doubly linked list data structure. In order to
remove from either the fron or back end of the deque in constant time, there
must be two pointers to both the first and last node as well as references to
both the next and previous nodes for any given node.

/* *****************************************************************************
 *  How much memory (in bytes) do your data types use to store n items
 *  in the worst case? Use the 64-bit memory cost model from Section
 *  1.4 of the textbook and use tilde notation to simplify your answer.
 *  Briefly justify your answers and show your work.
 *
 *  Do not include the memory for the items themselves (as this
 *  memory is allocated by the client and depends on the item type)
 *  or for any iterators, but do include the memory for the references
 *  to the items (in the underlying array or linked list).
 **************************************************************************** */

Randomized Queue:   ~  32n  bytes

Deque:              ~  48n  bytes

Randomized Queue: The worst case would be if the array was a quarter full
because even though the array only contains n items, the size of the array would
be 4n. And each of those unoccupied indices in the array would still take 8
bytes of memory for just being there. Therfore, it would take a total of 4n * 8,
or 32n bytes of memory.

Deque: Since we're using the tilda notation, we can just focus on the Nodes
class as that is dependent on n. For each node, there is an overhead of 16 bytes,
inner class overhead of 8 bytes, 2 Node references each of 8 bytes, and an item
reference of 8 bytes. 16+8+8+8=48 total bytes. So for n nodes, it would take
~48n bytes of memory.




/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */
There are no known bugs.

/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
I had trouble correctly implementing the edge cases, where it went from 0 nodes
to 1 node and from 1 node back down to 0 nodes.


/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */
