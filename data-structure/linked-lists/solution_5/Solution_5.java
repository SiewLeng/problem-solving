// https://www.hackerrank.com/challenges/delete-a-node-from-a-linked-list/problem?isFullScreen=true

package solution_5;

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

    public SinglyLinkedListNode getNodeByPosition(int position) {
        if (position >= 0 && position <= size - 1) {
            SinglyLinkedListNode node = this.head;
            for (int i = 1; i <= position; i++) {
                node = node.next;
            }
            return node;
        }
        return null;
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
            // prev -> curr 
            // new node is inserted between prev and curr
            if (position >= 0 && position <= this.size) {
                List<SinglyLinkedListNode> currPrevNext = getPrevCurrNextByPosition(position);
                SinglyLinkedListNode prev = currPrevNext.get(0);
                SinglyLinkedListNode curr = currPrevNext.get(1);

                if (prev != null) prev.next = node;
                node.next = curr;

                if (position == 0) this.head = node;
                if (position == size) this.tail = node;
                this.size += 1;
            }
        }
    }

    public void deleteNodeAtPosition(int position) {
        if (this.head != null) {
            if (position >= 0 && position <= size - 1) {
                // prev -> curr -> next
                // link prev to next
                // remove curr
                List<SinglyLinkedListNode> prevCurrNext = getPrevCurrNextByPosition(position);
                SinglyLinkedListNode prev = prevCurrNext.get(0);
                SinglyLinkedListNode curr = prevCurrNext.get(1);
                SinglyLinkedListNode next = prevCurrNext.get(2);
        
                if (prev == null && next == null) {
                    // only 1 item in the list
                    this.head = null;
                    this.tail = null;
                } else if (prev == null) {
                    // curr is the head
                    this.head = next;
                } else {
                    prev.next = next;
                    // curr is the tail
                    if (next == null) {
                        this.tail = prev;
                    }
                }
                curr.next = null;
                size -= 1;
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

public class Solution_5 {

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
            int position = Utility.convertLineToInt(br.readLine());
            list.deleteNodeAtPosition(position);
            list.printSinglyLinkedList(bw, " ");
        } catch (Exception e) {
        }
    }
    
}