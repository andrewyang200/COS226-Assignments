Programming Assignment 6: WordNet


/* *****************************************************************************
 *  Describe concisely the data structure(s) you used to store the
 *  information in synsets.txt. Why did you make this choice?
 **************************************************************************** */
I used two hashmaps to store the information in synsets.txt. The first hashmap
takes Integer type for the key, which stores the synsets id, and String type for
the value, which stores the synset associated with the id. This allows us to very
easily get the synset associated with the shortest common ancestor, which is
needed in the sca() method as it exists as a key-value pair in the hashmap.

To construct this hashmap, I would parse through the synset.txt file line by line,
and use the string split method to split the string into arrays whenever there is
a comma. Index 0 represents the id or key and indx 1 represents the synset or the
value in the hashmap.

The second hashmap takes String for the key, which stores the noun in the synset,
and a queue of integers, which stores all instances of the synset id in which the
noun appears. Doing so allows us to easily extract all the nouns in the nouns()
method and check whether a given noun is in the word net using the built-in
hashmap functions of keySet() and contains(), respectively. Additionally, when
computing the distance, we have already stored all instances in which the noun
appears in a queue, which implements the iterable interface. As such, we don't have
to manually account for all the edge cases such as one noun having only one
synset id and the other noun having multiple sysnet id. With all of them stored
in a queue, java knows to automatically call the ancestorSubset() method and
compute the sca on two iterables.

To construct this hashmap, I separated all the nouns in the synset using the
string split method. I then check to see if the noun already exists in the
hashmap. If so, I enqueue the associated id to the existing queue. If not, I
create a new queue and add the key-value pair to the hashmap.

/* *****************************************************************************
 *  Describe concisely the data structure(s) you used to store the
 *  information in hypernyms.txt. Why did you make this choice?
 **************************************************************************** */

I used a digraph to store the information in the hypernyms.txt because the
hypernym file is organized in a way where one synset is connected to another
synset. Naturally, if we treat the ids as individual nodes, we can represent the
entire hypernym data in a digraph. This also allows us naturally utilize the
shortest commmon ancestor class we wrote to compute the distance and sca of
associated nouns.

To construct the diagraph, I read each line in the txt file. The first node in
the file always represents v. The remaining nodes represent w. I then added an
edge between v and all possible w. Doing this for the entire file resulted in a
complete diagraph representation of the hypernyms.

/* *****************************************************************************
 *  Describe concisely the algorithm you use in the constructor of
 *  ShortestCommonAncestor to check if the digraph is a rooted DAG.
 *  What is the order of growth of the worst-case running times of
 *  your algorithm? Express your answer as a function of the
 *  number of vertices V and the number of edges E in the digraph.
 *  (Do not use other parameters.) Use Big Theta notation to simplify
 *  your answer.
 **************************************************************************** */

Description: I first checked to see if there exists a directed cycle. To do this,
I used the built in method hasCycle() in the DirectedCycle class. Next, I check
to see if the DAG is rooted or not. In order for a DAG to be rooted, there has
to be exactly one node in which the number of outdegrees is zero. To do so, I
parsed through all the vertices in the digraph and checked the outdegree of each.
I kept a counter to see how many vertices have zero outdegrees.



Order of growth of running time: Theta(E+V)


/* *****************************************************************************
 *  Describe concisely your algorithm to compute the shortest common ancestor
 *  in ShortestCommonAncestor. For each method, give the order of growth of
 *  the best- and worst-case running times. Express your answers as functions
 *  of the number of vertices V and the number of edges E in the digraph.
 *  (Do not use other parameters.) Use Big Theta notation to simplify your
 *  answers.
 *
 *  If you use hashing, assume the uniform hashing assumption so that put()
 *  and get() take constant time per operation.
 *
 *  Be careful! If you use a BreadthFirstDirectedPaths object, don't forget
 *  to count the time needed to initialize the marked[], edgeTo[], and
 *  distTo[] arrays.
 **************************************************************************** */

Description: The algorithm I used was Breadth First Search, and I used the built-in
BreadthFirstDirectedPaths, one for vertex v and one for vertex w. I then ran the two
BreadthFirstDirectedPaths on every possible node in the digraph. I first checked
to see if it was reachble from both v and w. If so, I calculated the total distance
of the path to the common ancestor. If the current distance is smaller than the
minDistance, then I updated the minDistance to the current distance and the sca
to the current node being search. Repeat this until all the nodes in the digraph
are searched.


                                 running time
method                  best case            worst case
--------------------------------------------------------
length()                theta(V)             theta(E+V)

ancestor()              theta(V)             theta(E+V)

lengthSubset()          theta(V)             theta(E+V)

ancestorSubset()        theta(V)             theta(E+V)



/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */
There are no known bugs or limitations.


/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
N/A

/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */
