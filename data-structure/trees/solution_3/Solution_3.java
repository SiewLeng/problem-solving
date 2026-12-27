// https://www.hackerrank.com/challenges/tree-height-of-a-binary-tree/problem?isFullScreen=true

package solution_3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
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

    public static int heightOfTreeNode(Node node) {
        if (node == null) {
            return -1;
        }
        int leftTreeHeight = heightOfTreeNode(node.left);
        int rightTreeHeight = heightOfTreeNode(node.right);
        return Math.max(leftTreeHeight, rightTreeHeight) + 1;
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


public class Solution_3 {

     public static Tree getATree(BufferedReader br) throws IOException {
        int n = Utility.convertLineToInt(br.readLine());
        Tree tree = new Tree();
        int[] datas = Utility.convertLineToIntArray(br.readLine());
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
            int height = Tree.heightOfTreeNode(tree.root);
            bw.write(String.valueOf(height));
        }
    }
    
}
