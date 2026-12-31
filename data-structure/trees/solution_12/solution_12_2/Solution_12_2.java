// https://www.hackerrank.com/challenges/is-binary-search-tree/problem

package solution_12.solution_12_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import utility.Utility;

class Node {

    int data = -1;
    Node left;
    Node right;
    
    @Override
    public String toString() {
        return "{data:" + this.data + "}";
    }

}

class Tree {

    Node root;
    
    Tree() {
        this.root = null;
    }

    boolean checkValidNode(Node node, int min, int max) {
        if (min == -1 && max == -1) return true; 
        if (min == -1) return node.data < max;
        if (max == -1) return node.data > min;
        return node.data > min && node.data < max;
    }

    boolean checkBST(Node node, int min, int max) {
        if (!(checkValidNode(node, min, max))) {
            return false;
        }
        if (node.left != null) {
            if (!checkBST(node.left, min, node.data)) {
                return false;
            }
        }
         if (node.right != null) {
            if (!checkBST(node.right, node.data, max)) {
                return false;
            }
        }
        return true;
    }

    static void inOrderTraversal(Node node, List<Node> nodes) {
        if (node == null) return;
        inOrderTraversal(node.left, nodes);
        nodes.add(node);
        inOrderTraversal(node.right, nodes);
    }

    private void constructTreeWithEmptyValues(Node node, int level) {
        if (level > 0) {
            if (node == null) {
                node = new Node();
                this.root = node;
            }

           node.left = new Node();
           constructTreeWithEmptyValues(node.left, level - 1);

           node.right = new Node();
           constructTreeWithEmptyValues(node.right, level - 1);
       }
    }

    private void fillUpTreeWithValues(int[] values) {
        List<Node> nodes = new ArrayList<>();
        Tree.inOrderTraversal(this.root, nodes);
        for (int i = 0; i < values.length; i++) {
            nodes.get(i).data = values[i];
        }

    }

    void addValuesToEmptyTree(int[] values, int level) {
        constructTreeWithEmptyValues(this.root, level);
        fillUpTreeWithValues(values);
    }

}

public class Solution_12_2 {

    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))
        ) {
            int level = Utility.convertLineToInt(br.readLine());
            int[] values = Utility.convertLineToIntArray(br.readLine());
            Tree tree = new Tree();
            tree.addValuesToEmptyTree(values, level);
            String result = tree.checkBST(tree.root, -1, -1) ? "Yes" : "No";
            bw.write(result);
        } catch (Exception e) {
        }
    }
}
