//import assignments.algorithms.GraphRepresentations;
import assignments.datastructures.*;
import assignments.sorting.*;

public class Test {
    public static void main(String[] args) {
        if (!checkAssertions()) {
            System.err.println("""
            ERROR: Some tests rely on assertions. Please run java with the -ea option, e.g.

                java -cp lib/* -ea src/Test.java
            """);
            System.exit(1);
        }

        assert runTests(args);
        System.out.println("All tests have passed without error.");
        System.exit(0);
    }

    private static boolean checkAssertions() {
        try {
            assert false;
        } catch (AssertionError e) {
            return true;
        }
        return false;
    }

    private static boolean runTests(String[] args) {
        // Test sorting algorithms.
        BubbleSort.main(args);
        /* Call additional main routines here as you create new sorting algorithms. */
        SelectionSort.main(args);
        InsertionSort.main(args);
        QuickSort.main(args);
        MergeSort.main(args);
        TreeSort.main(args);
        HeapSort.main(args);
        BucketSort.main(args);
        ShellSort.main(args);
        RadixSort.main(args);

        // Test data structures.
        KeyValuePair.main(args);
        /* Call additional main routines as you create new data strutures. */
        Vector.main(args);
        LinkedList.main(args);
        CircularLinkedList.main(args);
        BinarySearchTree.main(args);
        AVLTree.main(args);
        PriorityDequeuer.main(args);
        PriorityEnquerer.main(args);
        MinHeap.main(args);
        VectorSet.main(args);
        TreeSet.main(args);
        HashSet.main(args);
        HashMap.main(args);

        // Test graphs algorithms.
        // GraphRepresentations.main(args);
        
        return true;
    }
}
