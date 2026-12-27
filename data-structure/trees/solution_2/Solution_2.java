// https://www.hackerrank.com/challenges/tree-postorder-traversal/problem?isFullScreen=true

package solution_2;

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

    public static void visit(Node node, List<Integer> postOrderList) {
        if (node.left != null) {
            visit(node.left, postOrderList);
        }
        if (node.right != null) {
            visit(node.right, postOrderList);
        }
        postOrderList.add(node.data);

    }

    public List<Integer> postOrder() {
        List<Integer> postOrderList = new ArrayList<>();
        Tree.visit(root, postOrderList);
        return postOrderList;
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

}

public class Solution_2 {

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
            List<Integer> preOrderList = tree.postOrder();
            String result = preOrderList.stream().map(i -> String.valueOf(i)).collect(Collectors.joining(" "));
            bw.write(result);
        }
    }
}