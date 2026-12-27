// https://www.hackerrank.com/challenges/tree-preorder-traversal/problem?isFullScreen=true

package solution_1.solution_1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import utility.Utility;

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Tree {
    public Node root;

    public Tree() {
        this.root = null;
    }

    public static void visit(Node node, List<Integer> preOrderList) {
        preOrderList.add(node.data);

        if (node.left != null) {
            visit(node.left, preOrderList);
        }
        if (node.right != null) {
            visit(node.right, preOrderList);
        }
    }

    public List<Integer> preOrder() {
        List<Integer> preOrderList = new ArrayList<>();
        Tree.visit(root, preOrderList);
        return preOrderList;
    }

    public void insertNode(int data) {
        Node node = new Node(data);
        if (this.root == null) {
           this.root = node; 
        } else {
            Node curr = this.root;
            Node prev = null;
            boolean travelLeft = false;
            while (curr != null) {
                if (node.data <= curr.data) {
                    prev = curr;
                    curr = curr.left;
                    travelLeft = true;
                } else if (node.data > curr.data) {
                    prev = curr;
                    curr = curr.right;
                    travelLeft = false;
                }
            }
            if (travelLeft) {
                if (prev != null) prev.left = node;
            } else {
                if (prev != null) prev.right = node;
            }
        }
    }
}

public class Solution_1_2 {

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
            List<Integer> preOrderList = tree.preOrder();
            String result = preOrderList.stream().map(i -> String.valueOf(i)).collect(Collectors.joining(" "));
            bw.write(result);
        }
    }
}
