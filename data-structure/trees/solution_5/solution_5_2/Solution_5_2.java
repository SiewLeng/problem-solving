// https://www.hackerrank.com/challenges/tree-top-view/problem?isFullScreen=true

package solution_5.solution_5_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import utility.Utility;

class Node {
    int data;
    Node left;
    Node right;
    int horizontalDistance;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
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

    public List<Integer> topTreeView() {
        Map<Integer, Integer> record = new TreeMap<>();
        Queue<Node> queue = new ArrayDeque<>();
        this.root.horizontalDistance = 0;
        queue.add(this.root);
        while (!queue.isEmpty()) {
            Node node = queue.remove();
            
            // update the record
            // key of record store the horizontal distance of node
            if (!record.containsKey(node.horizontalDistance)) {
                record.put(node.horizontalDistance, node.data);
            }
            
            // push in the children to the queue as the parent is dequed
            Node left = node.left;
            Node right = node.right;
            if (left != null) {
                left.horizontalDistance = node.horizontalDistance - 1;
                queue.add(left);
            }
            if (right != null) {
                right.horizontalDistance = node.horizontalDistance + 1;
                queue.add(right);
            }
        }
        List<Integer> topTreeViewValues = new ArrayList<>();
        for (int key : record.keySet()) {
            topTreeViewValues.add(record.get(key));
        }
        return topTreeViewValues;
    }

}

public class Solution_5_2 {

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
