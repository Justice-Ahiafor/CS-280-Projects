// Completed October 24, 2026
package assignments.algorithms;

import java.util.Scanner;

/**
 * JosephusProblem: N people, numbered 1 to N, are sitting in a circle.
 * Starting at person 1, a hot potato is passed. After M passes, the person
 *  holding the hot potato is eliminated, the circle closes rank, and the
 *  game continues with the person who was sitting after the eliminated
 *  person picking up the hot potato. The last remaining person wins.
 * 
 * Thus, if M = 0, and N = 5, players are eliminated in order, and
 *  player 5 wins. If M = 1 and N = 5, the order of elimination is 2, 4, 1, 5.
 */
public class JosephusProblem {
    /**
     * Circle: A data structure that i created for this problem. It works like a
     *  circular Linked List that just remembers who is holding potato and who is
     *  sitting before him. This is because it lets me eliminate the one holding
     *  it in constant time, without just going in the circle for them.
     */
    private static class Circle {
        /**
         * One person in the circle, with a link to the person sitting next to him.
         */
        private static class Node {
            int player;         // The person's number
            Node next;          // The next person in the circle
        }
        private Node currNode;      // The person holding the potato
        private Node prevNode;      // The person sitting before the holder
        private int size;           // The number of people still in the circle

        /**
         * Players from 1 to N in a circle, and player 1 is holding the potato
         * 
         * @param N Total number of players.
         */
        Circle(int N) {
            this.size = N;
            Node first = new Node();
            first.player = 1;
            Node lastNode = first;

            // Players 2 to N
            for (int i = 2; i <= N; i ++) {
                lastNode.next = new Node();
                lastNode.next.player = i;
                lastNode = lastNode.next;
            }
            lastNode.next = first;      //  Last player in front of player 1
            currNode = first;
            prevNode = lastNode;
        }

        /**
         * Pass the potato in the circle
         * 
         * @param times how many times to pass it.
         */
        private void pass(int times) {
            int actualPass = times % size;
            for (int i = 0; i < actualPass; i ++) {
                prevNode = currNode;        // Both kind of move together
                currNode = currNode.next;
            }
        }

        /**
         * Eliminate the person holding the potato, and the circle reduces in size
         */
        private void eliminate() {
            prevNode.next = currNode.next;
            currNode = currNode.next;
            size --;
        }

        /**
         * Who is currently holding the potato.
         * 
         * @return the number of the person holding the potato
         */
        private int holder() {
            return currNode.player;
        }
    }
    /**
     * Finds the position of the last man standing.
     * 
     * @param N Total number of players.
     * @param M The elimination step.
     * 
     * @return the position of the lastManStanding.
     */
    private static Integer lastManStanding(int N, int M) {
        Circle circle = new Circle(N);
        while (circle.size > 1) {
            circle.pass(M);
            circle.eliminate();
        }
        return circle.holder();
    }
    /**
     * Run validation tests
     * @param args command-line arg
     */
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("Enter the number of passes in the game (M): ");
            int M = in.nextInt();

            System.out.println("Enter the number of people in the game (N): ");
            int N = in.nextInt();

            int lastMan = lastManStanding(N, M);
            System.out.println("Last man standing is the person at position " + lastMan + ".");
        }
    }
}
/*
 * RESEARCH AND HOW I CAME ABOUT WITH THIS PROGRAM
 * It took me about 2 hours everyday during the break and about 4 days to
 *  research and build this program with some youtube videos and a specific
 *  question I googled, the first was, "Without giving me the code, can you tell me how 
 *  to ask questions as inputs in java?" That's how I came up with the import 
 *  java.util.Scanner.
 * 
 * The youtube video basically gave me the visual representation of what
 *  the JosephusProblem looks like. That's how I thought about the circle
 *  representation because I couldn't use any data stucture form previous
 *  assignment. I initially used the circularLinkedList but then I realised I don't
 *  need all the features of the CircularLinkedList, so I had to
 *  create my own for this game. I basically needed a method that tracks the 
 *  person holding the potato currently, the person sitting before him.
 * 
 * I built this Circle class because its is specific and short for this problem.
 * It uses three methods for passing the potato around, eliminating the person with the potato,
 *  and the person currently holding the potato.
 * With respect to the previous Node I used in my Circle,
 *  it gives me the reference to the person behind him, and the person holding it can
 *  be retrieved because it happens in constant time, just like the circularlinkedlist 
 *  which makes reference to the tail.
 */
