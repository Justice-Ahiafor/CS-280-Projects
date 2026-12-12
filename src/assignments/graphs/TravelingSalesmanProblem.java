package assignments.graphs;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.jgrapht.ext.JGraphXAdapter;

import com.mxgraph.layout.mxCircleLayout;
import com.mxgraph.swing.mxGraphComponent;

import javax.swing.JFrame;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * TravelingSalesmanProblem
 * This program solves the Traveling Salesman Problem with thee Nearest Neighbor
 *  Heuristic greedy algorithm. My graph uses countries as vertices and the distance
 *  traveled between them as the edges.
 * 
 * Start from Ghana, the algorithm repeatedly visits the nearest unvisited country
 *  until all the countries are visited, then return back to Ghana.
 * 
 * The NNH is a greedy approximation, it has an efficient runtime of O(N^2) but doesn't
 *  guarantee the shortest possible Traveling Salesman tour.
 * 
 * Then the final route and distance traveled is shown on a JGraphT.
 */
public class TravelingSalesmanProblem {
    // Countries I'd like to visit from Ghana
    private static final List<String> Countries = List.of(
        "Ghana", "United States", "Germany", "Spain", "Nigeria", "Jamaica"
    );

    // Distances between the countries
    private static final double[][] DistanceBtnCountries = {
        {0, 10000, 5000, 4000, 800, 8000},      // Ghana to all 5 other countries
        {10000, 0, 6000, 6500, 9000, 3000},     // United States to all 5 other countries
        {5000, 6000, 0, 2000, 4200, 8000},      // Germany to all 5 other countries
        {4000, 6500, 2000, 0, 3500, 7000},      // Spain to all 5 other countries
        {800, 9000, 4200, 3500, 0, 8000},       // Nigeria to all 5 other countries
        {8000, 3000, 8000, 7000, 8000, 0}       // Jamaica to all 5 other countries
    };

    /**
     * Shows the actual graph as an image in JGrapht
     * a. The first one is the full graph of all the possible routes.
     * b. The second one is the TSP tour by the Nearest Neighbor algorithm.
     * 
     * @param graph the complete weighted graph
     * @param tour the countries in order of where to go first and then next
     */
    private static void showGraph(Graph<String, DefaultWeightedEdge> graph, List<String> tour) {
        // Adapter used to visualize the full graph
        JGraphXAdapter<String, DefaultWeightedEdge> fullAdapter = new JGraphXAdapter<>(graph);

        // Full graph with every path between every pair of country in a circle
        new mxCircleLayout(fullAdapter).execute(fullAdapter.getDefaultParent());

        // Style for every edge in the full graph
        for (DefaultWeightedEdge edge : graph.edgeSet()) {

            Object[] edgeObjects = {fullAdapter.getEdgeToCellMap().get(edge)};

            // Remove edge label like for example, Ghana: Nigeria
            fullAdapter.getModel().setValue(edgeObjects[0], "");

            // Arrowhead at the start
            fullAdapter.setCellStyles("startArrow", "classic", edgeObjects);
            fullAdapter.setCellStyles("startFill", "1", edgeObjects);
            fullAdapter.setCellStyles("startSize", "12", edgeObjects);

            // Arrowhead at the end
            fullAdapter.setCellStyles("endArrow", "classic", edgeObjects);
            fullAdapter.setCellStyles("endFill", "1", edgeObjects);
            fullAdapter.setCellStyles("endSize", "12", edgeObjects);
        }

        // Display for the full graph for size and location.
        JFrame frame = new JFrame("Full Graph");
        frame.add(new mxGraphComponent(fullAdapter));

        frame.setSize(700, 700);
        frame.setLocation(0, 0);
        frame.setVisible(true);


        // Actual tour route for TSP
        Graph<String, DefaultWeightedEdge> tourGraph = new SimpleWeightedGraph<>(DefaultWeightedEdge.class);

        // Add each visited country as a vertex
        for (String country: tour) tourGraph.addVertex(country);

        // Edges for the order in which I traveled
        for (int i = 0; i < tour.size(); i ++) {
            String from = tour.get(i);
            String to = tour.get((i + 1) % tour.size());

            tourGraph.setEdgeWeight(tourGraph.addEdge(from, to), graph.getEdgeWeight(graph.getEdge(from, to)));
        }

        // Adapter used to visualize the tour graph
        JGraphXAdapter<String, DefaultWeightedEdge> tourAdapter = new JGraphXAdapter<>(tourGraph);

        // Tour graph with every path between every pair of country in a circle
        new mxCircleLayout(tourAdapter).execute(tourAdapter.getDefaultParent());
        
        // One color for every path
        String[] pathColors = {
            "#E6194B",  // red
            "#3CB44B",  // green
            "#FFE119",  // yellow
            "#4363D8",  // blue
            "#F58231",  // orange
            "#911EB4"   // purple
        };

        // Style for every edge in the full graph
        for (int i = 0; i < tour.size(); i ++) {
            String from = tour.get(i);
            String to = tour.get((i + 1) % tour.size());

            DefaultWeightedEdge edge = tourGraph.getEdge(from, to);

            Object [] pathObjects = {tourAdapter.getEdgeToCellMap().get(edge)};

            // Remove edge label like for example, Ghana: Nigeria.
            tourAdapter.getModel().setValue(pathObjects[0], "");
            
            // Color for every route
            tourAdapter.setCellStyles("strokeColor", pathColors[i % pathColors.length], pathObjects);
            tourAdapter.setCellStyles("strokeWidth", "4", pathObjects);

            // Arrow at the beginning
            /*
            drawAdapter.setCellStyles("startArrow", "classic", pathObjects);
            drawAdapter.setCellStyles("startFill", "1", pathObjects);
            drawAdapter.setCellStyles("startSize", "12", pathObjects);
            */

            // Arrowhead at the end
            tourAdapter.setCellStyles("endArrow", "classic", pathObjects);
            tourAdapter.setCellStyles("endFill", "1", pathObjects);
            tourAdapter.setCellStyles("endSize", "12", pathObjects);
        }

        // Display for the tour graph for size and location.
        JFrame tourFrame = new JFrame("Tour Graph");
        tourFrame.add(new mxGraphComponent(tourAdapter));

        tourFrame.setSize(700, 700);
        tourFrame.setLocation(720, 0);
        tourFrame.setVisible(true); 
    }

    /**
     * The total distance traveled from one country to another.
     * Runtime complexity of O(N).
     * 
     * @param graph the complete weighted graph
     * @param tour the countries in order of where to go first and then next
     * @return the total distance it takes to travel all this countries
     */
    private static double calculateCost(Graph<String,DefaultWeightedEdge> graph, List<String> tour) {
        double totalCost = 0;

        for (int i = 0; i < tour.size(); i ++) {
            String from = tour.get(i);
            String to = tour.get((i + 1) % tour.size());      // That way i can go back to the start.

            totalCost += graph.getEdgeWeight(graph.getEdge(from, to));
        }

        return totalCost;
    }

    /**
     * Nearest Neighbor Heuristic greedy algorithm, starts at the first country, 
     *  then to the closest country that hasn't been visited, until every country
     *  is visited. Runtime complexity of O(N^2).
     * 
     * @param graph the complete weighted graph
     * @return the countries I visited in order
     */
    private static List<String> nearestNeighbor(Graph<String,DefaultWeightedEdge> graph) {
        // The order in which I visited the countries
        List<String> tour = new ArrayList<>();

        // Tracks the countries I visited already
        Set<String> visitedCountry = new HashSet<>();

        String currentCountry = Countries.get(0);           // Start from Ghana

        tour.add(currentCountry);
        visitedCountry.add(currentCountry);

        // Keep going until every country is visited
        while (tour.size() < Countries.size()) {
            String nearestCountry = null;

            double nearestDistance = Double.POSITIVE_INFINITY;

            // Take a look at every unvisited country and take the closest one
            for (String country: Countries) {
                if (visitedCountry.contains(country)) continue;

                double X = graph.getEdgeWeight(graph.getEdge(currentCountry, country));

                // The first will always be taken, then the closer one kind of replaces it
                if (X < nearestDistance) {
                    nearestDistance = X;
                    nearestCountry = country;
                }
            }
            // Go to the closest country and continue from there
            tour.add(nearestCountry);
            visitedCountry.add(nearestCountry);
            currentCountry = nearestCountry;
        }
        return tour;
    }

    /**
     * Builds a complete weighted undirected graph
     * Runtime complexity of O(N^2).
     * 
     * @return the graph of the countries
     */
    private static Graph<String, DefaultWeightedEdge> createGraph() {
        Graph<String, DefaultWeightedEdge> graph = new SimpleWeightedGraph<>(DefaultWeightedEdge.class);

        // One vertex for each country
        for (String currentCountry: Countries) graph.addVertex(currentCountry);

        // One edge for each pair of countries
        for (int i = 0; i < Countries.size(); i ++) {
            for (int j = i + 1; j < Countries.size(); j ++) {
                DefaultWeightedEdge edge = graph.addEdge(Countries.get(i), Countries.get(j));

                graph.setEdgeWeight(edge, DistanceBtnCountries[i][j]);
            }
        }
        return graph;
    }

    /**
     * Run validation tests.
     * 
     * @param args command-line args
     */
    public static void main(String[] args) {
        Graph<String, DefaultWeightedEdge> graph = createGraph();

        List<String> tour = nearestNeighbor(graph);

        double totalCost = calculateCost(graph, tour);

        System.out.println("Justice's dream vacation trip will be a tour from " +
         String.join(" to ", tour) + " and then finally back to " + tour.get(0) + ".");
        System.out.println("Total cost: " + totalCost + "km");

        // Display the graph on the JGrapht interface
        showGraph(graph, tour);
    }
}
