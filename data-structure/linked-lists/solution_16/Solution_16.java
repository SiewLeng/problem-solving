// https://www.hackerrank.com/challenges/reverse-a-doubly-linked-list/problem?isFullScreen=true

package solution_16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import utility.Utility;

class DoublyLinkedListNode {
    public int data;
    public DoublyLinkedListNode prev;
    public DoublyLinkedListNode next;
    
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

    public void insertNode(int nodeData) {
        DoublyLinkedListNode node = new DoublyLinkedListNode(nodeData);
        if (this.head == null) {
            // both head and tail are null, then it is empty
            this.head = node;
            this.tail = node;
        } else {
            // head -> null, list has only 1 item, then head = tail
            // head -> ...> tail -> null
            this.tail.next = node;
            node.prev = this.tail;
            this.tail = node;
        }
    }

    public void reverse() {
        if (this.head != this.tail) {
            DoublyLinkedListNode curr = this.head;
            DoublyLinkedListNode prev = curr.prev;
            DoublyLinkedListNode next = curr.next;
            // null -> head -> node1 -> tail-> null 
            // null <- head    node1 -> tail-> null, curr = head
            // null <- head <- node1    tail-> null, curr = node1
            // null <- head <- node1 <- tail   null, curr = tail
            while (curr != null) {
                if (prev == null) {
                    // make the old head to be the tail
                    this.tail = curr;
                } else if (next == null) {
                    // make the old tail to be the head
                }   this.head = curr;

                // update curr's links
                curr.next = prev;
                curr.prev = next;
                
                prev = curr;
                curr = next;
                next = (curr != null) ? curr.next : null;
            }
        }
    }

    public void printDoublyLinkedList(BufferedWriter bw, String sep) throws IOException{
        if (this.head != null) {
            DoublyLinkedListNode node = this.head;
            while (node != null) {
                bw.write(String.valueOf(node.data));
                node = node.next;
                if (node != null) bw.write(sep); 
            }
        }
    }
}

public class Solution_16 {
    
    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int tests = Utility.convertLineToInt(br.readLine());
            List<DoublyLinkedList> lists = new ArrayList<>();
            IntStream.range(0, tests).forEach(test -> {
                DoublyLinkedList list = new DoublyLinkedList();
                try {
                    int listSize = Utility.convertLineToInt(br.readLine());
                    IntStream.range(0, listSize).forEach(i -> {
                        try {
                            int nodeData = Utility.convertLineToInt(br.readLine());
                            list.insertNode(nodeData);
                        } catch (IOException e) {
                        }
                    });
                    lists.add(list);
                } catch (IOException e) {
                }
            });
            for (DoublyLinkedList list: lists) {
                list.reverse();
                list.printDoublyLinkedList(bw, " ");
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}
