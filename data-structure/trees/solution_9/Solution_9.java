// https://www.hackerrank.com/challenges/binary-search-tree-lowest-common-ancestor/problem

package solution_9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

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

    public void insert(int data) {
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

    public Node LCA(int v1, int v2) {
        Node curr = this.root;
        while (true) {
            if (v1 < curr.data && v2 < curr.data) {
                curr = curr.left;
            } else if (v1 > curr.data && v2 > curr.data) {
                curr = curr.right;
            } else if (v1 <= curr.data && v2 >= curr.data) {
                break;
            }
        }
        return curr;
    }
}

public class Solution_9 {

    public static Tree getATree(BufferedReader br) throws IOException {
        int n = Utility.convertLineToInt(br.readLine());
        int[] datas = Utility.convertLineToIntArray(br.readLine());
        Tree tree = new Tree();
        for (int i = 0; i < n; i++) {
            tree.insert(datas[i]);
        }
        return tree;
    }

    public static void main(String[] args) throws IOException {
        try (
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            Tree tree = getATree(br);
            int[] array = Utility.convertLineToIntArray(br.readLine());
            Arrays.sort(array);
            Node lcaNode = tree.LCA(array[0], array[1]);
            bw.write(String.valueOf(lcaNode.data));
        }
    }
    
}
