// https://www.hackerrank.com/challenges/insert-a-node-at-a-specific-position-in-a-linked-list/problem?isFullScreen=true

package solution_4;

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
            // new node is inserted between firstNode and secondNode
            // firstNode has index of position - 1
            // secondNode has index of position
            if (position >= 0 && position <= size) {
                SinglyLinkedListNode firstNode = getNodeByPosition(position - 1);
                SinglyLinkedListNode secondNode = getNodeByPosition(position);
                if (firstNode != null) firstNode.next = node;
                node.next = secondNode;
                if (position == 0) this.head = node;
                if (position == size) this.tail = node; 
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