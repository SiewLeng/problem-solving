// https://www.hackerrank.com/challenges/merge-two-sorted-linked-lists/problem?isFullScreen=true

package solution_9;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import utility.Utility;

class SinglyLinkedList {

    public SinglyLinkedListNode head;
    public SinglyLinkedListNode tail;

    public void insertNode(int data) {
        SinglyLinkedListNode node = new SinglyLinkedListNode(data);

        if (this.head == null) {
            // head = null & tail = null
            this.head = node;
            this.tail = node;
        } else {
            // head -> null and head = tail (1 item)
            // head -> tail -> null         (2 item)
            // head -> ... -> tail -> null  (3 or more)
            this.tail.next = node;
            this.tail = node;
        }
    }

    public void printSinglyLinkedList(BufferedWriter bw, String sep) throws IOException {
        SinglyLinkedListNode curr = this.head;
        while (curr != null) {
            bw.write(String.valueOf(curr.data));
            curr = curr.next;
            if (curr != null) bw.write(sep); 
        }
    }
     
    public static void mergeHeadToSinglyLinkedList(SinglyLinkedList listWithHeadToRemoved, SinglyLinkedList mergedList) {
        if (listWithHeadToRemoved.head != null) {
            SinglyLinkedListNode headNext = listWithHeadToRemoved.head.next;

            // the tail of mergedList = the head of listWithHeadToRemoved
            if (mergedList.tail == null) {
                mergedList.tail = listWithHeadToRemoved.head;
            } else {
                mergedList.tail.next = listWithHeadToRemoved.head;
                mergedList.tail = mergedList.tail.next;
            }
            mergedList.tail.next = null;
            
            // if the mergeList is empty
            if (mergedList.head == null) {
                mergedList.head = mergedList.tail;
            }
            
            // update head of listWithHeadToRemoved
            listWithHeadToRemoved.head = headNext;
        }
    }

    public static SinglyLinkedList mergeLists(SinglyLinkedList listA, SinglyLinkedList listB) {
        SinglyLinkedList mergeList = new SinglyLinkedList();

        while (listA.head != null && listB.head != null) {
            if (listA.head.data <= listB.head.data) {
                mergeHeadToSinglyLinkedList(listA, mergeList);
            } else {
                mergeHeadToSinglyLinkedList(listB, mergeList);
            }
        }

        while (listA.head != null) {
            mergeHeadToSinglyLinkedList(listA, mergeList);
        }

        while (listB.head != null) {
            mergeHeadToSinglyLinkedList(listB, mergeList);
        }

        return mergeList;
    }
}

class SinglyLinkedListNode {
    public int data;
    public SinglyLinkedListNode next;

    public SinglyLinkedListNode(int data) {
        this.data = data;
        this.next = null;
    }
    
}

public class Solution_9 {

    public static SinglyLinkedList getASingleLinkedList(BufferedReader br) throws IOException {
        int n = Utility.convertLineToInt(br.readLine().trim());
        SinglyLinkedList linkedList = new SinglyLinkedList();
        for (int i = 0; i < n; i++) {
            int data = Utility.convertLineToInt(br.readLine().trim());
            linkedList.insertNode(data);
        }
        return linkedList;
    }

    public static void main(String[] args) {
        try (
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter wr = new BufferedWriter(new OutputStreamWriter(System.out))) {
                int testCases = Utility.convertLineToInt(br.readLine().trim());
                for (int i = 0; i < testCases; i++) {
                    SinglyLinkedList firstList = getASingleLinkedList(br);
                    SinglyLinkedList secondList = getASingleLinkedList(br);
                    SinglyLinkedList mergedList = SinglyLinkedList.mergeLists(firstList, secondList);
                    mergedList.printSinglyLinkedList(wr, " ");
                    wr.newLine();
                }
        } catch (Exception e) {
        }
        
    }
}
