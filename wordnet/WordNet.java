import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.StdOut;

import java.util.HashMap;
import java.util.Set;

public class WordNet {

    // maps integer id (key) to synsets (value)
    private HashMap<Integer, String> mapId;

    // maps noun in synsets (key) to each of its associated integer id (value)
    private HashMap<String, Queue<Integer>> mapNoun;

    // stores the Shortest Common Ancestor of a given digraph
    private ShortestCommonAncestor sca;

    // constructor takes the name of the two input files
    public WordNet(String synsets, String hypernyms) {
        if (synsets == null || hypernyms == null) throw new
                IllegalArgumentException("");

        mapId = new HashMap<>();
        mapNoun = new HashMap<>();

        // number of vertices in synsets
        int numV = readSynset(synsets);

        // represents the hypernym relationships, where each synset id is a vertex
        Digraph G = readHypernym(hypernyms, numV);

        sca = new ShortestCommonAncestor(G);
    }

    // helper method that stores the information in synsets in two hashmaps
    // and returns the number of vertices
    private int readSynset(String synsets) {
        int numV = 0;
        In synset = new In(synsets);
        while (synset.hasNextLine()) {
            numV++;
            String line = synset.readLine();
            String[] arr = line.split(",");

            int id = Integer.parseInt(arr[0]);

            mapId.put(id, arr[1]);

            String[] nouns = arr[1].split(" ");

            for (String noun : nouns) {
                // checks to see iif the hashmap already contains the key
                if (mapNoun.containsKey(noun)) {
                    mapNoun.get(noun).enqueue(id);
                }
                // if the key does not exist, create a new queue and put in hashmap
                else {
                    Queue<Integer> queue = new Queue<>();
                    queue.enqueue(id);
                    mapNoun.put(noun, queue);
                }
            }
        }

        return numV;
    }

    // helper method that return a digraph representation of the hypernyms file
    private Digraph readHypernym(String hypernyms, int numV) {
        Digraph G = new Digraph(numV);
        In hypernym = new In(hypernyms);
        while (hypernym.hasNextLine()) {
            String line = hypernym.readLine();
            String[] arr = line.split(",");
            int v = Integer.parseInt(arr[0]);

            for (int i = 1; i < arr.length; i++) {
                G.addEdge(v, Integer.parseInt(arr[i]));
            }
        }
        return G;
    }


    // the set of all WordNet nouns
    public Iterable<String> nouns() {
        Set<String> nouns = mapNoun.keySet();
        return nouns;
    }

    // is the word a WordNet noun?
    public boolean isNoun(String word) {
        if (word == null) throw new IllegalArgumentException("");
        return mapNoun.containsKey(word);
    }

    // a synset (second field of synsets.txt) that is a shortest common ancestor
    // of noun1 and noun2 (defined below)
    public String sca(String noun1, String noun2) {
        if (noun1 == null || noun2 == null) throw new IllegalArgumentException("");
        int node = sca.ancestorSubset(mapNoun.get(noun1), mapNoun.get(noun2));
        return mapId.get(node);
    }

    // distance between noun1 and noun2 (defined below)
    public int distance(String noun1, String noun2) {
        if (noun1 == null || noun2 == null) throw new IllegalArgumentException("");
        return sca.lengthSubset(mapNoun.get(noun1), mapNoun.get(noun2));

    }

    // unit testing (required)
    public static void main(String[] args) {
        String synset = "synsets.txt";
        String hypernym = "hypernyms.txt";
        WordNet net = new WordNet(synset, hypernym);

        // test nouns()
        for (String noun : net.nouns()) {
            StdOut.println(noun);
        }

        StdOut.println();

        // tests sca()
        StdOut.println(net.sca("white_marlin", "mileage"));

        // test isNoun()
        StdOut.println(net.isNoun("municipality")); // true
        StdOut.println(net.isNoun("President")); // true
        StdOut.println(net.isNoun("President1")); // false

        // test distance()
        StdOut.println(net.distance("white_marlin", "mileage")); // 23
        StdOut.println(net.distance("Black_Plague", "black_marlin")); // 33
        StdOut.println(net.distance("American_water_spaniel", "histology")); // 27
        StdOut.println(net.distance("Brown_Swiss", "barrel_roll")); // 29
    }

}
