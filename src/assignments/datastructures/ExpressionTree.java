// Completed October 24, 2026
package assignments.datastructures;

import java.util.Scanner;

/**
 * ExpressionTree: The leaves of an expression tree are operands, such as constants or variables names,
 *  and the other nodes contain the operators. This particular tree happens to be binary, because all the
 *  operators are binary, and although this is the simplest case, its possible for a node to have only one
 *  child, as is the case with the unary minus operator.
 * We can evaluate an expression tree, T, by applying the operator at the root to the values obtained by
 *  recursively evaluating the left and right subtrees. 
 * We can produce an expression by recursively producing a parenthesized left expression, then printing
 *  out the operator at the root, and finally recursively producing a parenthesized right expression. 
 * This general strategy is an inorder traversal.
 */
public class ExpressionTree {
    private Node root;      // Top of the tree
    private String text;    // Expression with no spaces
    private int spot;       // The spot I want to read
    /**
     * Initialize an ExpressionTree
     * 
     * @param expression the expression
     */
    public ExpressionTree(String expression) {
        this.text = expression.replaceAll("\\s+", "");    // No spaces, tabs, etc, even if the user types spaces
        this.spot = 0;
        this.root = expression();                   // Everything in the expression
    }
    /**
     * Calculate the value of the expression
     * 
     * @return the value
     */
    public double calculate() {
        return calculate(this.root);
    }
    /**
     * Recursively calculate the value of the expression
     * 
     * @param node the root of the subtree
     * @return the value of the subtree
     */
    private double calculate(Node node) {
        // Base case for when node is empty
        if (node == null) return 0;

        if (node.left == null && node.right == null) {
            // Had to look up how to convert a string to double
            return Double.parseDouble(node.data);
        }
        // Calculate based on whats needed
        double left = calculate(node.left);
        double right = calculate(node.right);
        // Now lets do it
        if (node.data.equals("+")) return left + right;
        if (node.data.equals("-")) return left - right;
        if (node.data.equals("*")) return left * right;
        else {
            return left / right;
        }
    }

    /**
     * Starting from the current spot, read the whole expression, 
     *  it's some terms joined by addition or subtraction.
     * 
     * @return the node with the expression
     */
    private Node expression() {
        Node node = readOperation();

        while (spot < text.length()) {
            char operator = text.charAt(spot);
            // plus or minus
            if (operator != '+' && operator != '-') {
                break;
            }
            spot++;
            Node right = readOperation();
            node = new Node(String.valueOf(operator), node, right);
        }
        return node;
    }
    /**
     * Starting from the current spot, read a number from the text
     * 
     * @return the node with the number
     */
    private Node readNumber() {
        int start = spot;
        // Before the decimal point
        while (spot < text.length()
            && text.charAt(spot) >= '0'
            && text.charAt(spot) <= '9') {
            spot ++;
        }
        // if there is a decimal point, or the numbers after
        if (spot < text.length() && text.charAt(spot) == '.') {
            spot ++;
            while (spot < text.length()
                && text.charAt(spot) >= '0'
                && text.charAt(spot) <= '9') {
                spot ++;
            }
        }
        return new Node(text.substring(start, spot), null, null);
    }
    /**
     * Starting from the current spot, read the value from the text,
     *  it's the smallest part of the expression,
     *  it can be a number, a parenthesis or unary minus.
     * 
     * @return the node with the factor
     */
    private Node readValue() {
        // Unary minus
        if (text.charAt(spot) == '-') {
            spot ++;
            return new Node("-", new Node("0", null, null), readValue());
        } 
        // Handles brackets and parenthesis
        if (text.charAt(spot) == '(' || text.charAt(spot) == '[') {
            spot ++;

            Node node = expression();

            // Skip the closing bracket or parenthesis
            if (text.charAt(spot) == ')') spot ++;
            else if (text.charAt(spot) == ']') spot ++;

            return node;
        }
        // Any other thing must be a number
        return readNumber();
    }
    /**
     * Starting from the current spot, read the values,
     *  it's some values joined by multiplication and division.
     * 
     * @return the node with the term
     */
    private Node readOperation() {
        Node node = readValue();
        
        while (spot < text.length()) {
            char operator = text.charAt(spot);
            // multiple or divide
            if (operator != '*' && operator != '/') break;

            spot++;

            Node right = readValue();

            node = new Node(String.valueOf(operator), node, right);
        }
        return node;
    }
    /**
     * An encapsulation of a value with two pointers, suitable for an Expression tree.
     */
    private class Node {
        String data;
        Node left;      // Left child.
        Node right;     // Right child.

        /**
         * Initialize a node with no children.
         * @param data the data value
         * @param left the left child
         * @param right the right child
         */
        Node(String data, Node left, Node right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }
    
    /**
     * Perform an in-order traversal of the tree.
     */
    public void inorder() {
        inorder(this.root);
    }
    /**
     * Used recursion to perform inorder traversal
     * @param root the root of the subtree
     */
    private void inorder(Node root) {
        // Base case for empty subtree
        if (root == null) return;
        // Traverse left, traverse root, traverse right
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    /**
     * Run validation tests
     * @param args command-line args
     */
    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("Type an expression: ");
            String expString = in.nextLine();

            ExpressionTree tree = new ExpressionTree(expString);
            System.out.println("Answer to your given expression is " + tree.calculate());
        }
    }
}

/*
 * RESEARCH AND HOW I CAME UP WITH THIS PROGRAM
 *
 * It took me about an hour to two hours for about 4 days during the fall break to understand
 *  and  calculate the expression tree and how the expressions can be represented as
 *  binary trees. I watched some YouTube videos and read the expression trees
 *  from the textbook in other to understand how the operators become parent nodes
 *  and numbers become leaf nodes.
 *
 * One of the most difficult parts was figuring out how to read the expression
 *  one character at a time while building the tree. 
 * I researched how recursive parsing works and learned that expressions can be broken
 *  into smaller parts. This made me  separate the work into methods, namely, readNumber(),
 *  readValue(), and readOperation().
 *
 * I also looked up how Java converts strings into values, which made
 *  me use Double.parseDouble() when I was evaluating the leaf nodes of the tree.
 *
 * I used recursion for constructing the tree and for calculating it. 
 * When building the tree, each operator becomes a parent node
 * whose children represent the left and right sides of the expression. When I was
 *  calculating the result, I made the program recursively calculate the left and the
 *  right subtrees before using the operator stored in the current node.
 */
