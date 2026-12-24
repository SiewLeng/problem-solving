// https://www.hackerrank.com/challenges/get-the-value-of-the-node-at-a-specific-position-from-the-tail/problem?isFullScreen=true

package solution_10;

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

    public int valueOfNode(int positionFromTail) {
        Deque<SinglyLinkedListNode> stack = new ArrayDeque<>();
        SinglyLinkedListNode curr = this.head;
        int valueOfNode = -1;
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }
        for (int i = 0; i <= positionFromTail; i++) {
            SinglyLinkedListNode node = stack.pop();
            if (i == positionFromTail) valueOfNode = node.data;
        }
        return valueOfNode;
    }

    public void printSinglyLinkedList(BufferedWriter bw, String sep) throws IOException {
        SinglyLinkedListNode node = this.head;
        while (node != null) {
            System.out.print(String.valueOf(node.data));
            node = node.next;
            if (node != null) {
                System.out.print(sep);
            }
        }
    }
}

public class Solution_10 {

    public static SinglyLinkedList getSinglyLinkedList(BufferedReader br) throws IOException {
        SinglyLinkedList list = new SinglyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            list.insertNodeAtTail(Utility.convertLineToInt(br.readLine()));
        }
        return list;
    }
    
    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int testCases = Utility.convertLineToInt(br.readLine());
            for (int i = 0; i < testCases; i++) {
                SinglyLinkedList llist = getSinglyLinkedList(br);
                int positionFromTail =  Utility.convertLineToInt(br.readLine());
                int valueOfNode = llist.valueOfNode(positionFromTail);
                bw.write(String.valueOf(valueOfNode));
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}