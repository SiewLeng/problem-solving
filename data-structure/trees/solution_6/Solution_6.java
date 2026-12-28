// https://www.hackerrank.com/challenges/tree-level-order-traversal/problem

package solution_6;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import utility.Utility;

class Node {
    int data;
    Node left;
    Node right;
    int horizontalDistance;
    int depth;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.depth = 0;
        this.horizontalDistance = 0;
    }
}

class Tree {
    public Node root;

    public Tree() {
        this.root = null;
    }

    public void insertNode(int data) {
        Node node = new Node(data);
        if (this.root == null) {
            this.root = node;
        } else {
            Node curr = this.root;
            while (true) {
                if (node.data <= curr.data) {
                    if (curr.left != null) {
                        curr = curr.left;
                    } else {
                        curr.left = node;
                        break;
                    }
                } else if (node.data > curr.data) {
                    if (curr.right != null) {
                        curr = curr.right;
                    } else {
                        curr.right = node;
                        break;
                    }
                }
            }
        } 
    }

    public List<Integer> levelOrderTraversal() {
        List<Integer> result = new ArrayList<>();
        Deque<Node> queue = new ArrayDeque<>();
        queue.add(this.root);
        while (!queue.isEmpty()) {
            Node node = queue.remove(); // deque the parent
            result.add(node.data);
            
            // add the children to the queue
            Node left = node.left;
            Node right = node.right;
            if (left != null) queue.add(left);
            if (right != null) queue.add(right); 
        }
        return result;
    }
}

public class Solution_6 {

     public static Tree getATree(BufferedReader br) throws IOException {
        int n = Utility.convertLineToInt(br.readLine());
        int[] datas = Utility.convertLineToIntArray(br.readLine());
        Tree tree = new Tree();
        for (int i = 0; i < n; i++) {
            tree.insertNode(datas[i]);
        }
        return tree;
    }

    public static void main(String[] args) throws IOException {
        try (
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            Tree tree = getATree(br);
            List<Integer> result = tree.levelOrderTraversal();
            Utility.printIntArrayList(result, bw);
        }
    }
    
}
