// https://www.hackerrank.com/challenges/print-the-elements-of-a-linked-list-in-reverse/problem?isFullScreen=true

package solution_6;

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

    public static void reversePrint(BufferedWriter bw, String sep, SinglyLinkedList list) throws IOException {
        Deque<SinglyLinkedListNode> stack = new ArrayDeque<>();
        SinglyLinkedListNode curr = list.head;
        while (curr != null) {
            stack.push(curr);
            curr = curr.next;
        }
        while (!stack.isEmpty()) {
            SinglyLinkedListNode node = stack.pop();
            bw.write(String.valueOf(node.data));
            if (!stack.isEmpty()) bw.write(sep); 
        }
    }
}

public class Solution_6 {
    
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
                Result.reversePrint(bw, "\n", list);
                bw.newLine();
            }
        } catch (Exception e) {
        }
    }
    
}
