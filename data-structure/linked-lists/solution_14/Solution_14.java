//  https://www.hackerrank.com/challenges/insert-a-node-into-a-sorted-doubly-linked-list/problem?isFullScreen=true

package solution_14;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import utility.Utility;

 class DoublyLinkedListNode {
    public int data;
    public DoublyLinkedListNode next;
    public DoublyLinkedListNode prev;

    public DoublyLinkedListNode(int nodeData) {
        this.data = nodeData;
        this.next = null;
        this.prev = null;
    }
}

class DoublyLinkedList {
    public DoublyLinkedListNode head;
    public DoublyLinkedListNode tail;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void insertNode(int data) {
        DoublyLinkedListNode node = new DoublyLinkedListNode(data);
        if (this.head == null) {
            // list is empty
            this.head = node;
            this.tail = node;
        } else {
            // null -> head -> null           (1 item)
            // null -> head -> tail -> null   (2 items)
            this.tail.next = node;
            node.prev = this.tail;
            this.tail = node;
        }
    }

    public void sortedInsert(int data) {
        DoublyLinkedListNode node = new DoublyLinkedListNode(data);
        DoublyLinkedListNode curr = null;
        if (node.data > this.head.data) {
            curr = this.head;
            while (curr != null) {
                if (node.data > curr.data) {
                    curr = curr.next;
                } else {
                    // prev.data < node.data <= curr.data
                    break;
                }
            }
        }
        if (curr == null) {
            // node.data <= head.data
            // node has to be inserted before head  node -> head
            node.next = this.head;
            this.head.prev = node;
            this.head = node;
        } else {
            // node.data > head.data
            // prev.data < node.data <= curr.data
            // prev <- node <- curr; node has to be inserted between prev and curr
            DoublyLinkedListNode prev = curr.prev;

            prev.next = node;
            node.prev = prev;

            node.next = curr;
            curr.prev = node;
        }
    }

    public void printDoublyLinkedList(BufferedWriter bw, String sep) throws IOException {
        DoublyLinkedListNode node = this.head;
        while (node != null) {
            int data = node.data;
            bw.write(String.valueOf(data));
            node = node.next;
            if (node != null) bw.write(sep);
        }
    }

}

public class Solution_14 {

    public static DoublyLinkedList getDoublyLinkedList(BufferedReader br) throws IOException {
        DoublyLinkedList llist = new DoublyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int data = Utility.convertLineToInt(br.readLine());
            llist.insertNode(data);
        }
        return llist;
    }

    public static void main(String[] args) {
        try (
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int testCases = Utility.convertLineToInt(br.readLine());
            for (int i = 0; i < testCases; i++) {
                DoublyLinkedList llist =  getDoublyLinkedList(br);
                int data = Utility.convertLineToInt(br.readLine());
                llist.sortedInsert(data);
                llist.printDoublyLinkedList(bw, " ");
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
   
}
