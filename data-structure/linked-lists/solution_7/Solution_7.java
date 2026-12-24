// https://www.hackerrank.com/challenges/reverse-a-linked-list/problem?isFullScreen=true

package solution_7;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.stream.IntStream;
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
}

class Result {

    public static SinglyLinkedListNode reverse_1(SinglyLinkedList list) {
        // prev -> curr -> next
        // null -> head -> node1 -> node2 -> tail -> null; 
        // null <- head  node1 -> node2 -> tail -> null; curr = head
        // null <- head <- node1 node2 -> tail -> null;  curr = node1
        // null <- head <- node1 <- node2 tail -> null;  curr = node2
        // null <- head <- node1 <- node2 <- tail null;  curr = tail

        if (list.head != list.tail) {
            SinglyLinkedListNode prev = null;
            SinglyLinkedListNode curr = list.head;
            SinglyLinkedListNode next = curr.next;
            while (curr!= null) {
                // make the old head to be tail
                if (prev == null) list.tail = curr; 
                // make the old tail to be head
                if (next == null) list.head = curr; 
                // rewire the link
                curr.next = prev;
                // curr move to next
                prev = curr;
                curr = next;
                next = curr != null ? curr.next : null;
            }
        }
        return list.head;
    }

    public static SinglyLinkedListNode reverse_2(SinglyLinkedList list) {
        Deque<SinglyLinkedListNode> stack = new ArrayDeque<>();
        SinglyLinkedListNode curr = list.head;
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }

        SinglyLinkedListNode oldtail = stack.pop();
        SinglyLinkedListNode next = oldtail;

        // curr -> next
        // head -> node1 -> node2 -> tail
        // head -> node1 -> node2 <- tail; curr = node2
        // head -> node1 <- node2 <- tail; curr = node1
        // head <- node1 <- node2 <- tail; curr = head
        // null <- head <- node1 <- node2 <- tail; 
        while (!stack.isEmpty()) {
            curr = stack.pop();
            next.next = curr;
            next = curr;
        }
        if (next != null) next.next = null;
        SinglyLinkedListNode oldhead = next;

        list.head = oldtail;
        list.tail = oldhead;

        return list.head;
    }
}

class SinglyLinkedListPrintHelper {
    public static void printList(BufferedWriter bw, SinglyLinkedListNode node, String sep) throws IOException {
        while (node != null) {
            bw.write(String.valueOf(node.data));
            node = node.next;
            if (node != null) {
                bw.write(sep);
            }
        }
    }
}

public class Solution_7 {
    
    public static void main(String[] args) {
        try(
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out))) {
            int tests = Utility.convertLineToInt(br.readLine());
            List<SinglyLinkedList> lists = new ArrayList<>();
            IntStream.range(0, tests).forEach(test -> {
                SinglyLinkedList list = new SinglyLinkedList();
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
            for (SinglyLinkedList list: lists) {
                SinglyLinkedListNode head = Result.reverse_1(list);
                SinglyLinkedListPrintHelper.printList(bw, head, " ");
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}
