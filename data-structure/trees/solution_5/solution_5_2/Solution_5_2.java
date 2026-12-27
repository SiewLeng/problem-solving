// https://www.hackerrank.com/challenges/tree-top-view/problem?isFullScreen=true

package solution_5.solution_5_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import utility.Utility;

class Node {
    int data;
    Node left;
    Node right;
    int nodeHorizontalDistance;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.nodeHorizontalDistance = 0;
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

    private static void breadthFirstTraversal(
        List<List<Object>> nodesAtSameHeight, Map<Integer, Integer> record) {
        if (nodesAtSameHeight.isEmpty()) return;

        List<List<Object>> nodesAtNextHeight = new ArrayList<>();
        for (List<Object> nodeWithHorizontal : nodesAtSameHeight) {
            Node node = (Node) nodeWithHorizontal.get(0);
            int nodeHorizontalDistance = (int) nodeWithHorizontal.get(1);

            // update the record
            // key of record holds the horizontal distance
            if (!record.containsKey(nodeHorizontalDistance)) {
                record.put(nodeHorizontalDistance, node.data);
            }

            // uppdate the nodesAtNextHeight
            Node left = node.left;
            Node right = node.right;
            if (left != null) {
                List<Object> leftNodeWithHorizontal = new ArrayList<>();
                leftNodeWithHorizontal.add(left);
                leftNodeWithHorizontal.add(nodeHorizontalDistance - 1);
                nodesAtNextHeight.add(leftNodeWithHorizontal);
            }
            if (right != null) {
                List<Object> rightNodeWithHorizontal = new ArrayList<>();
                rightNodeWithHorizontal.add(right);
                rightNodeWithHorizontal.add(nodeHorizontalDistance + 1);
                nodesAtNextHeight.add(rightNodeWithHorizontal);
            }
        }
        breadthFirstTraversal(nodesAtNextHeight, record);
    }

    public List<Integer> topTreeView() throws IOException {
        List<Object> nodeHorizontalDistance = new ArrayList<>();
        nodeHorizontalDistance.add(this.root);
        nodeHorizontalDistance.add(0);
        List<List<Object>> nodesAtZeroHeight = new ArrayList<>();
        nodesAtZeroHeight.add(nodeHorizontalDistance);
        Map<Integer, Integer> record = new TreeMap<>();
        breadthFirstTraversal(nodesAtZeroHeight, record);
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
