// https://www.hackerrank.com/challenges/compare-two-linked-lists/problem?isFullScreen=true

package solution_8;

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

    public static int compare_list(SinglyLinkedList llist1, SinglyLinkedList llist2) {
        SinglyLinkedListNode curr1 = llist1.head;
        SinglyLinkedListNode curr2 = llist2.head;
        while (curr1 != null && curr2 != null) {
            if (curr1.data != curr2.data) {
                return 0;
            }
            curr1 = curr1.next;
            curr2 = curr2.next;
        }
        if (curr1 != null) return 0;
        if (curr2 != null) return 0;
        return 1;
    }
}

public class Solution_8 {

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
                SinglyLinkedList llist1 = getSinglyLinkedList(br);
                SinglyLinkedList llist2  = getSinglyLinkedList(br);
                int compare = SinglyLinkedList.compare_list(llist1, llist2);
                bw.write(String.valueOf(compare));
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}
