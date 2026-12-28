package assignment_1;

import java.util.Arrays;

public class Main {

    // 1. Write a program to clone an array
    public static class Q1_CloneArray {
        public static int[] cloneArray(int[] original) {
            if (original == null) return null;
            int[] copy = new int[original.length];
            for (int i = 0; i < original.length; i++) {
                copy[i] = original[i];
            }
            return copy;
        }

        public static void main(String[] args) {
            int[] arr = {10, 20, 30, 40, 50};
            int[] cloned = cloneArray(arr);
            System.out.println("Original: " + Arrays.toString(arr));
            System.out.println("Cloned: " + Arrays.toString(cloned));
        }
    }

    // 3. Write a program in Java to remove a specific element from an array
    public static class Q3_RemoveSpecificElement {
        public static int[] removeElement(int[] arr, int target) {
            if (arr == null || arr.length == 0) return arr;
            int index = -1;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == target) {
                    index = i;
                    break;
                }
            }
            if (index == -1) return arr;
            int[] result = new int[arr.length - 1];
            for (int i = 0, j = 0; i < arr.length; i++) {
                if (i != index) {
                    result[j++] = arr[i];
                }
            }
            return result;
        }

        public static void main(String[] args) {
            int[] arr = {10, 20, 30, 40, 50};
            int[] updated = removeElement(arr, 30);
            System.out.println("After: " + Arrays.toString(updated));
        }
    }

    // 5. Write a function to concatenate two linked lists
    static class SNode {
        int data;
        SNode next;

        SNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static SNode concatenate(SNode head1, SNode head2) {
        if (head1 == null) return head2;
        if (head2 == null) return head1;
        SNode current = head1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = head2;
        return head1;
    }

    // 7. Write a function to search for element in singly linked list and return its position
    public static int searchPosition(SNode head, int target) {
        SNode current = head;
        int position = 1;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }

    // 9. Write a function to remove at specific position from singly linked list
    public static SNode removeAtPosition(SNode head, int position) {
        if (head == null || position < 0) return head;
        if (position == 0) {
            return head.next;
        }
        SNode current = head;
        for (int i = 0; i < position - 1 && current.next != null; i++) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
        return head;
    }

    // 11. Write a function to traverse a doubly linked list in reverse and print all the elements
    static class DNode {
        int data;
        DNode prev;
        DNode next;

        DNode(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void printReverse(DNode head) {
        if (head == null) return;
        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        while (tail != null) {
            System.out.print(tail.data + " ");
            tail = tail.prev;
        }
        System.out.println();
    }

    // 13. Write a function to insert a node at a specific position in a circular linked list
    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static CNode insertAtPosition(CNode head, int data, int position) {
        CNode newNode = new CNode(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        if (position == 0) {
            CNode tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }
        CNode current = head;
        for (int i = 0; i < position - 1 && current.next != head; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    // 15. Write a function to search for an element in a circular linked list
    public static boolean searchCircular(CNode head, int target) {
        if (head == null) return false;
        CNode current = head;
        do {
            if (current.data == target) {
                return true;
            }
            current = current.next;
        } while (current != head);
        return false;
    }

    public static void main(String[] args) {
        // اختبار Q1 و Q3
        Q1_CloneArray.main(args);
        Q3_RemoveSpecificElement.main(args);

        // اختبار Singly Linked List (5, 7, 9)
        SNode list1 = new SNode(1);
        list1.next = new SNode(2);
        SNode list2 = new SNode(3);
        list2.next = new SNode(4);
        SNode merged = concatenate(list1, list2);
        System.out.println("Position of 3: " + searchPosition(merged, 3));
        merged = removeAtPosition(merged, 1);
        System.out.println("Position of 3 after remove: " + searchPosition(merged, 3));

        // اختبار Doubly Linked List (11)
        DNode dHead = new DNode(10);
        DNode dSecond = new DNode(20);
        DNode dThird = new DNode(30);
        dHead.next = dSecond;
        dSecond.prev = dHead;
        dSecond.next = dThird;
        dThird.prev = dSecond;
        System.out.print("Reverse DLL: ");
        printReverse(dHead);

        // اختبار Circular Linked List (13, 15)
        CNode cHead = null;
        cHead = insertAtPosition(cHead, 100, 0);
        cHead = insertAtPosition(cHead, 200, 1);
        cHead = insertAtPosition(cHead, 50, 0);
        System.out.println("Found 200 in CLL? " + searchCircular(cHead, 200));
    }
}
