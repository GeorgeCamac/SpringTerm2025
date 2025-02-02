package BinaryTrees;

import java.util.Stack;

public class BinaryTree {
   static class Node{
        String value;
        Node left, right;

        Node(String value){
            this.value = value;
            left = right = null;
        }
   }

   public String inOrderTraverse(String equation){
    StringBuilder inOrder = new StringBuilder();
    Stack<Character> operators = new Stack<>();
    for(char c: equation.toCharArray()){
        if (Character.isDigit(c)) {
            inOrder.append(c);
        }
        while (!operators.isEmpty() && operators.peek() != '(') {
            inOrder.append(operators.pop());
        }
        operators.pop();
    }

    return (String)inOrder;
   }

    public static void main(String[] args) {
        retrieval test = new retrieval();
        test.creatingTree();
    }

}
