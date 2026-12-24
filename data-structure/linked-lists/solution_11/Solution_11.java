// https://www.hackerrank.com/challenges/delete-duplicate-value-nodes-from-a-sorted-linked-list/problem?isFullScreen=true

package solution_11;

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
        SinglyLinkedListNode prev = null;
        SinglyLinkedListNode curr = this.head;
        SinglyLinkedListNode next = curr.next;

        // // when curr is at the tail, don't shift to left.
        while (next != null) {
            prev = curr;
            curr = next;
            next = curr.next;

            if (prev.data == curr.data) {
                // prev -> curr -> next
                // remove curr
                // link pre to next
                prev.next = next;
                curr.next = null;

                // update the curr to prev since curr is removed
                // on next iteration next will be curr
                curr = prev;
                next = curr.next;
                if (next == null) this.tail = prev;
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

public class Solution_11 {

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