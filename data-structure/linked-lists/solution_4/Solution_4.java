// https://www.hackerrank.com/challenges/insert-a-node-at-a-specific-position-in-a-linked-list/problem?isFullScreen=true

package solution_4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.List;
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
    public int size = 0;

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public List<SinglyLinkedListNode> getPrevCurrNextByPosition(int position) {
        // curr has index of position 
        // prev has index of position - 1
        // next has index of position + 1
        // head has index of 0
        if (position >= 0 && position <= size) {
            SinglyLinkedListNode prev = null;
            SinglyLinkedListNode curr = this.head;
            SinglyLinkedListNode next = curr.next;
                
            for (int i = 1; i <= position; i++) {
                prev = curr;
                curr = next;
                next = curr != null ? curr.next : null;
            }

            List<SinglyLinkedListNode> arr = Arrays.asList(prev, curr, next);
            return arr;
        }
        return null;
    } 

    public void insertNodeAtPosition(int nodeData, int position) {
        SinglyLinkedListNode node = new SinglyLinkedListNode(nodeData);
        if (this.head == null) {
            // the list is empty
            this.head = node;
            this.tail = node;
            this.size += 1;
        } else {
            // head -> null            (1 item)
            // head -> tail -> null    (2 item)
            // prev -> curr
            // new node is inserted between prev and curr
            if (position >= 0 && position <= size) {
                List<SinglyLinkedListNode> currPrevNext = getPrevCurrNextByPosition(position);
                SinglyLinkedListNode prev = currPrevNext.get(0);
                SinglyLinkedListNode curr = currPrevNext.get(1);
                if (prev != null) prev.next = node;
                node.next = curr;
                if (prev == null) this.head = node;
                if (curr == null) this.tail = node; 
                this.size += 1;
            }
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
}

public class Solution_4 {

    public static SinglyLinkedList getSinglyLinkedList(BufferedReader br) throws IOException {
        SinglyLinkedList list = new SinglyLinkedList();
        int n = Utility.convertLineToInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int data = Utility.convertLineToInt(br.readLine());
            list.insertNodeAtPosition(data, list.size);
        }
        return list;
    }
    
    public static void main(String[] args) {
        try(
            var br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            SinglyLinkedList list = getSinglyLinkedList(br);
            int nodeData = Utility.convertLineToInt(br.readLine());
            int position = Utility.convertLineToInt(br.readLine());
            list.insertNodeAtPosition(nodeData, position);
            list.printSinglyLinkedList(bw, " ");
        } catch (Exception e) {
        }
    }
    
}