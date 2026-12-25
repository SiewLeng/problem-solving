// https://www.hackerrank.com/challenges/delete-duplicate-value-nodes-from-a-sorted-linked-list/problem?isFullScreen=true

package solution_11.solution_11_1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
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

    public void removeDuplicatedValues() {
        if (this.head != null && this.head.next != null) {
            SinglyLinkedListNode prev = this.head;
            SinglyLinkedListNode curr = prev.next;
            SinglyLinkedListNode next = curr.next;

            while (curr != null) {
                if (prev.data == curr.data) {
                    // prev -> curr -> next
                    // remove curr
                    // link pre to next
                    prev.next = next;
                    curr.next = null;

                    curr = next;
                    next = curr != null ? curr.next : null;
                    if (next == null) this.tail = prev;
                } else {
                    prev = curr;
                    curr = next;
                    next = curr != null ? curr.next : null;
                }
            }
        }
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

public class Solution_11_1 {

    public static SinglyLinkedList getSinglyLinkedList(BufferedReader br) throws IOException {
        SinglyLinkedList llist = new SinglyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            llist.insertNodeAtTail(Utility.convertLineToInt(br.readLine()));
        }
        return llist;
    }
    
    public static void main(String[] args) throws IOException {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int t = Utility.convertLineToInt(br.readLine());
            SinglyLinkedList[] llists = new SinglyLinkedList[t];
            for (int i = 0; i < t; i++) {
                llists[i] = getSinglyLinkedList(br);
            }
            for (int i = 0; i < t; i++) {
                SinglyLinkedList llist = llists[i];
                llist.removeDuplicatedValues();
                llist.printSinglyLinkedList(bw, " ");
                bw.newLine();
            }
            
        }
    }
    
}