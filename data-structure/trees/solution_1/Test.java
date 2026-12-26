package solution_1;

class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int data) {
        this.data = data;
    }
}

public class Test {

    public static void main(String[] args) {
        Node root = null;
        Node curr = root; // assign null value to curr, not memory reference of root
        Node node = new Node(5);
        curr = node; // assign memory reference of node to curr. curr and node point to same Node
        curr.data = 10;
        System.out.println("root: " + root);
        System.out.println("curr: " + curr.data);
        System.out.println("node: " + node.data);
    }
    
}
