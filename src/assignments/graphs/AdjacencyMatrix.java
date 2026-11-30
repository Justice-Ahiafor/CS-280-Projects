package assignments.graphs;

import java.util.Set;
import java.util.HashSet;

public class AdjacencyMatrix {
    private boolean[][] matrix;

    /**
     * Construct an AdjacencyList representation of a graph with vertices V and edges E.
     * @param V a set of vertices, labeled with integers
     * @param E a set of edges
     * 
     * NOTE: In this assignment, the vertices will always be labeled from 0 up to n
     * 
     */
    public AdjacencyMatrix(Set<Integer> V, Set<Edge> E) {
        int n = V.size();
        this.matrix = new boolean[n][n];
        for (Edge e: E) {
            this.matrix[e.src][e.tgt] = true;
        }
    }

    /**
     * Report whether or not this graph has a given edge.
     * @param e the Edge
     */
    public boolean hasEdge(Edge e) {
        return matrix[e.src][e.tgt];
    }

    /**
     * Construct an AdjacencyMatrix representation of the graph G.
     * @param G the graph, as an AdjacencyList
     */
    public AdjacencyMatrix(AdjacencyList G) {
        // TODO implement this method
        this(G.getVertices(), G.getEdges());
    }

    /**
     * Return a set of vertices in this graph.
     * 
     * Each vertex is represented by an integer.
     * 
     * @return A Set of Integer
     */
    public Set<Integer> getVertices() {
        // TODO implement this method
        Set<Integer> vertices = new HashSet<>();

        for (int i = 0; i < this.matrix.length; i ++) vertices.add(i);

        return vertices;
    }

    /**
     * Return a set of Edges in this graph.
     * @return A Set of Edge
     */
    public Set<Edge> getEdges() {
        // TODO implement this method
        Set<Edge> edges = new HashSet<>();

        for (int src = 0; src < this.matrix.length; src ++) {
            
            for (int tgt = 0; tgt < this.matrix[src].length; tgt ++) {
                if (this.matrix[src][tgt]) edges.add(new Edge(src, tgt));
            }
        }
        return edges;
    }
}
