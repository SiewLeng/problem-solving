// https://www.hackerrank.com/challenges/swap-nodes-algo/problem

package solution_10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import utility.Utility;

class Node {
    public int data;
    public Node left;
    public Node right;
    public int depth;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.depth = 0;
    }

    public String toString() {
        return "{" + "data:" + this.data + " depth:" + this.depth + "}";
    }
}

class Tree {

    public Node root;
    public Map<Integer, List<Node>> depthNodesMap;
    public int height;

    public Tree() {
        this.root = null;
        this.depthNodesMap = new HashMap<>();
        this.height = 0;
    }

    public void addNode(Node node, Node left, Node right) {
        if (this.root == null) {
            node.depth = 1;
            this.root = node;
        }
        if (left != null) {
            node.left = left;
            left.depth = node.depth + 1;
        }
        if (right!= null) {
            node.right = right;
            right.depth = node.depth + 1;
        }
        if (!depthNodesMap.containsKey(node.depth)) {
            List<Node> nodesAtSameDepth = new ArrayList<>();
            depthNodesMap.put(node.depth, nodesAtSameDepth);
        } 
        depthNodesMap.get(node.depth).add(node);

        if (node.depth > this.height) {
            this.height = node.depth;
        }
    }

    public static void inOrderTraversal(Node node, List<Integer> nodeValues) {
        if (node.left != null) inOrderTraversal(node.left, nodeValues);
        nodeValues.add(node.data);
        if (node.right != null) inOrderTraversal(node.right, nodeValues);
    }

}

public class Solution_10 {

    public static void swapNodeForQuery(int query, Tree tree, BufferedWriter bw) throws IOException {
        bw.write("query: " + query + "\n");
        for (int i = query ; i <= tree.height; i += query) {
            bw.write("i: "+ i + "\n");
            List<Node> nodes = tree.depthNodesMap.get(i);
            for (Node node : nodes) {
                bw.write("node: " + node.toString() + "\n");
                bw.write("node.left: " + (node.left == null ? null : node.left.toString()) + "\n");
                bw.write("node.right: " + (node.right == null ? null : node.right.toString()) + "\n");
                Node left = node.left;
                Node right = node.right;
                node.left = right;
                node.right = left;
                bw.write("node_: " + node.toString() + "\n");
                bw.write("node.left_: " + (node.left == null ? null : node.left.toString()) + "\n");
                bw.write("node.right_: " + (node.right == null ? null : node.right.toString()) + "\n");
            }
        }
    }

    public static Tree constructTree(List<List<Integer>> indexes, BufferedWriter bw) throws IOException {

        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < indexes.size(); i++) {
            nodes.add(new Node(i + 1));
        }

        Tree tree = new Tree();

        for (int i = 0; i < indexes.size(); i++) {
            Node node = nodes.get(i);

            int leftIndex = indexes.get(i).get(0);
            Node left = leftIndex != -1 ? nodes.get(leftIndex - 1) : null;

            int rightIndex = indexes.get(i).get(1);
            Node right = rightIndex != -1 ? nodes.get(rightIndex - 1) : null;
            
            tree.addNode(node, left, right);
        }
        return tree;
    }

    public static List<List<Integer>> swapNodes(List<List<Integer>> indexes, List<Integer> queries, BufferedWriter bw) throws IOException {
        Tree tree = constructTree(indexes, bw);

        bw.write("tree.height: " + tree.height + "\n");
        
        Map<Integer, List<Node>> map = tree.depthNodesMap;

        for (Entry<Integer, List<Node>> entry: map.entrySet()) {
            bw.write("depth: " + String.valueOf(entry.getKey()) + "\n");
            bw.write("nodes: " + entry.getValue().toString() + "\n");
        }

        
        List<List<Integer>> results = new ArrayList<>();
        for (int query: queries) {
            swapNodeForQuery(query, tree, bw);
            List<Integer> nodeValues = new ArrayList<>();
            Tree.inOrderTraversal(tree.root, nodeValues);
            results.add(nodeValues);
        }
        return results;
    }

    public static void main(String[] args) {

        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int n = Utility.convertLineToInt(br.readLine());
            List<List<Integer>> indexes = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                List<Integer> indexPair = Utility.convertLineToIntArrayList(br.readLine());
                indexes.add(indexPair);
            }
            int t = Utility.convertLineToInt(br.readLine());
            List<Integer> queries = new ArrayList<>();
            for (int i = 0; i < t; i++) {
                int query = Utility.convertLineToInt(br.readLine());
                queries.add(query);
            }

            List<List<Integer>> results = swapNodes(indexes, queries, bw);
            for (List<Integer> result: results) {
                bw.write(result.toString());
                bw.newLine();
            }
        } catch (Exception e) {
        }
        
    }
    
}
