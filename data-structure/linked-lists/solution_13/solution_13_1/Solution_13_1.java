// https://www.hackerrank.com/challenges/find-the-merge-point-of-two-joined-linked-lists/problem?isFullScreen=true

package solution_13.solution_13_1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import utility.Utility;

class SinglyLinkedListNode {
    public int data;
    public SinglyLinkedListNode next;

    public SinglyLinkedListNode(int nodeData) {
        this.data = nodeData;
        this.next = null;
    }
}

class SinglyLinkedList {
    public SinglyLinkedListNode head;
    public SinglyLinkedListNode tail;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertNodeAtTail(int nodeData) {
        SinglyLinkedListNode node = new SinglyLinkedListNode(nodeData);
        if (this.head == null) {
            // when the list is empty
            this.head = node;
            this.tail = node;
        } else {
            // head -> null           (1 items)
            // head -> tail -> null   (2 items)
            this.tail.next = node;
            this.tail = node;
        }
    }

    public SinglyLinkedListNode getNodeByPosition(int position) {
        // if position == 0; node = head
        SinglyLinkedListNode node = this.head;
        for (int i = 1; i <= position; i++) {
            node = node.next;
        }
        return node;
    }

    public Deque<SinglyLinkedListNode> getStackNodes() {
        SinglyLinkedListNode curr = this.head;
        Deque<SinglyLinkedListNode> stack = new ArrayDeque<>();
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }
        return stack;
    }

    public static int findMergeNodeValue(SinglyLinkedList llist1, SinglyLinkedList llist2) {
        Deque<SinglyLinkedListNode> stack1 = llist1.getStackNodes();
        Deque<SinglyLinkedListNode> stack2 = llist2.getStackNodes();
        int data = -1;
        while (!stack1.isEmpty() && !stack2.isEmpty()) {
            SinglyLinkedListNode node1 = stack1.pop();
            SinglyLinkedListNode node2 = stack2.pop();
            if (node1 == node2) {
                data = node1.data;
            } else {
                break;
            }
        }
        return data;
    }

    public void printSinglyLinkedList(BufferedWriter bw, String sep) throws IOException {
        SinglyLinkedListNode node = this.head;
        while (node != null) {
            bw.write(String.valueOf(node.data));
            node = node.next;
            if (node != null) {
                bw.write(sep);
            }
        }
    }

}

public class Solution_13_1 {

    public static SinglyLinkedList getSinglyLinkedList(BufferedReader br) throws IOException {
        SinglyLinkedList llist = new SinglyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            llist.insertNodeAtTail(Utility.convertLineToInt(br.readLine()));
        }
        return llist;
    }

    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int testCases = Utility.convertLineToInt(br.readLine());
            for (int i = 0; i < testCases; i++) {
                // index = 0, node is at the head!!
                // list2's tail is merged to list1 node with specified index 
                int index = Utility.convertLineToInt(br.readLine());
                SinglyLinkedList llist1 = getSinglyLinkedList(br);
                SinglyLinkedList llist2 = getSinglyLinkedList(br);
                SinglyLinkedListNode mergedNode = llist1.getNodeByPosition(index);
                llist2.tail.next = mergedNode;
                llist2.tail = llist1.tail;
                int mergedNodeValue = SinglyLinkedList.findMergeNodeValue(llist1, llist2);
                bw.write(String.valueOf(mergedNodeValue));
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}
