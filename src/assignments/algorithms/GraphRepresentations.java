package assignments.algorithms;

import java.util.Set;
import java.util.HashSet;

import assignments.graphs.AdjacencyList;
import assignments.graphs.AdjacencyMatrix;
import assignments.graphs.Edge;

public class GraphRepresentations {
    public static void main(String[] args) {
        Set<Integer> vertices = new HashSet<>();

        vertices.add(0);
        vertices.add(1);
        vertices.add(2);
        vertices.add(3);
        vertices.add(4);

        Set<Edge> edges = new HashSet<>();

        edges.add(new Edge(0, 1));
        edges.add(new Edge(0, 2));
        edges.add(new Edge(1, 2));
        edges.add(new Edge(2, 3));
        edges.add(new Edge(3, 4));

        AdjacencyMatrix matrix = new AdjacencyMatrix(vertices, edges);
        
        AdjacencyList list = new AdjacencyList(vertices, edges);

        AdjacencyMatrix listToMatrix = new AdjacencyMatrix(list);

        AdjacencyList MatrixToList = new AdjacencyList(matrix);

        // Tests for the convertion
        if (vertices.equals(listToMatrix.getVertices()) && edges.equals(listToMatrix.getEdges())) {
            System.out.println("Tests Pass!");
        }
        else {
            System.out.println("Tests Fail!");
        }

        if (vertices.equals(MatrixToList.getVertices()) && edges.equals(MatrixToList.getEdges())) {
            System.out.println("Tests Pass!");
        }
        else {
            System.out.println("Tests Fail!");
        }
        System.out.println();

        System.out.println("Edges");
        for (Edge edge : edges) {
            System.out.println(edge.src + " -> " + edge.tgt);
        }
        System.out.println();

        System.out.println("Adjacency Matrix");
        System.out.println("  0 1 2 3 4");       // column
        // row
        for (int source = 0; source < vertices.size(); source++) {
            System.out.print(source + " ");

            for (int target = 0; target < vertices.size(); target++) {
                System.out.print(matrix.hasEdge(new Edge(source, target)) ? 1 : 0);
                System.out.print(" ");
            }

            System.out.println();
        }
        System.out.println();

        System.out.println("Adjacency List");
        for (int source = 0; source < vertices.size(); source++) {
            System.out.print(source + " -> [");

            for (int target = 0; target < vertices.size(); target++) {
                if (list.hasEdge(new Edge(source, target))) System.out.print(target + ", ");
            }

            System.out.println("]");
        }
    }
}
