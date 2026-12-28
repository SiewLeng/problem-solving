// https://www.hackerrank.com/challenges/tree-top-view/problem?isFullScreen=true

package solution_5.solution_5_3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

    private void depthFirstTraversal(Node node, Map<Integer, Node> record) {
        if (node == null) return;

        Node left = node.left;
        Node right = node.right;
       
        if (!record.containsKey(node.horizontalDistance)) {
            record.put(node.horizontalDistance, node);
        } else {
            Node oldNode = record.get(node.horizontalDistance);
            if (node.depth < oldNode.depth) {
                record.put(node.horizontalDistance, node);
            }
        }

        if (left != null) { 
            left.horizontalDistance = node.horizontalDistance - 1;
            left.depth = node.depth + 1;
        }
        if (right != null) { 
            right.horizontalDistance = node.horizontalDistance + 1;
            right.depth = node.depth + 1;
        }

        depthFirstTraversal(left, record);
        depthFirstTraversal(right, record);
    }   

    public List<Integer> topTreeView() {
        Map<Integer, Node> record = new HashMap<>();
        this.root.horizontalDistance = 0;
        this.root.depth = 0;
        depthFirstTraversal(this.root, record);
        
        List<Integer> topTreeViewValues = new ArrayList<>();
        List<Integer> horizontalDistances = new ArrayList<>(record.keySet());
        Collections.sort(horizontalDistances);
        for (int horizontalDistance : horizontalDistances) {
            topTreeViewValues.add(record.get(horizontalDistance).data);
        }
        return topTreeViewValues;
    }
}

public class Solution_5_3 {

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
            List<Integer> topTreeViewValues = tree.topTreeView();
            Utility.printIntArrayList(topTreeViewValues, bw);
        }
    }
    
}