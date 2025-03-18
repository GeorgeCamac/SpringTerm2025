package BinaryTrees;

import java.util.Stack;

public class BinaryTreeTest {
    Node root;

    // Check if a string is an operator
    private boolean checkSymbol(String x) {
        return x.equals("+") || x.equals("-") || x.equals("*") || x.equals("/") || x.equals("^");
    }

    // Define the precedence of operators
    private int order(String x) {
        switch (x) {
            case "+": case "-": return 1;
            case "*": case "/": return 2;
            case "^": return 3;
            default: return -1;
        }
    }

    // Build the binary expression tree from the equation
    public void createBinaryTree(String equation) {
        Stack<Node> numbers = new Stack<>();
        Stack<String> operators = new Stack<>();
        String num = "";

        for (char x : equation.toCharArray()) {
            if (Character.isDigit(x)) {
                num += x; // Build multi-digit numbers
            } else {
                if (!num.isEmpty()) {
                    numbers.push(new Node(num)); // Push the number
                    num = "";
                }
                if (checkSymbol(String.valueOf(x))) {
                    while (!operators.isEmpty() && order(operators.peek()) >= order(String.valueOf(x))) {
                        processOperator(numbers, operators.pop());
                    }
                    operators.push(String.valueOf(x));
                }
            }
        }
        if (!num.isEmpty()) {
            numbers.push(new Node(num)); // Push the last number
        }
        while (!operators.isEmpty()) {
            processOperator(numbers, operators.pop());
        }
        root = numbers.pop();
    }

    // Process operators to create subtrees
    private void processOperator(Stack<Node> numbers, String operator) {
        if (numbers.size() < 2) return; // Prevent stack underflow
        Node right = numbers.pop();
        Node left = numbers.pop();
        Node newNode = new Node(operator);
        newNode.left = left;
        newNode.right = right;
        numbers.push(newNode);
    }

    // Evaluate the binary expression tree
    public int evaluate(Node node) {
        if (node == null) return 0;
        if (!checkSymbol(node.value)) {
            return Integer.parseInt(node.value);
        }

        int leftVal = evaluate(node.left);
        int rightVal = evaluate(node.right);

        switch (node.value) {
            case "+": return leftVal + rightVal;
            case "-": return leftVal - rightVal;
            case "*": return leftVal * rightVal;
            case "/": return leftVal / rightVal;
            case "^": return (int) Math.pow(leftVal, rightVal);
            default: return 0;
        }
    }

    // In-order traversal
    public void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.print(node.value + " ");
            inOrderTraversal(node.right);
        }
    }

    public static void main(String[] args) {
        BinaryTreeTest tree = new BinaryTreeTest();

        String equation = "12+4*5-6/2"; // Example input with multi-digit number
        tree.createBinaryTree(equation);

        System.out.print("In-order Traversal of the Tree: ");
        tree.inOrderTraversal(tree.root);
        System.out.println();

        int result = tree.evaluate(tree.root);
        System.out.println("Evaluated Result: " + result);
    }
}