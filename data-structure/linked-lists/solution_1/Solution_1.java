// https://www.hackerrank.com/challenges/print-the-elements-of-a-linked-list/problem?isFullScreen=true

package solution_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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

    public void insertNode(int nodeData) {
        SinglyLinkedListNode node = new SinglyLinkedListNode(nodeData);
        if (this.head == null) {
            // both head and tail are null, then it is empty
            this.head = node;
            this.tail = node;
        } else {
            // head -> null, list has only 1 item, then head = tail
            // head -> ...> tail -> null
            this.tail.next = node;
            this.tail = node;
        }
    }

    public static void printSinglyLinkedList(SinglyLinkedListNode head) throws IOException {
        SinglyLinkedListNode node = head;
        String sep = "\n";
        while (node != null) {
            System.out.print(String.valueOf(node.data));
            node = node.next;
            if (node != null) {
                System.out.print(sep);
            }
        }
    }
}

public class Solution_1 {

    public static SinglyLinkedList getSinglyLinkedList(BufferedReader br) throws IOException {
        SinglyLinkedList list = new SinglyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            list.insertNode(Utility.convertLineToInt(br.readLine()));
        }
        return list;
    }
    
    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            SinglyLinkedList list = getSinglyLinkedList(br);
            SinglyLinkedList.printSinglyLinkedList(list.head);
        } catch (Exception e) {
        }
    }
}
