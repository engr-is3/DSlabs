package assignment_2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class Main {

    // 1. Write a function to reverse a string using Stack.
    public static String reverseString(String s) {
        if (s == null) return null;
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder(s.length());
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    // 2. Write a function to sort a stack using only another Stack.
    public static Deque<Integer> sortStack(Deque<Integer> input) {
        Deque<Integer> temp = new ArrayDeque<>();
        while (!input.isEmpty()) {
            int curr = input.pop();
            while (!temp.isEmpty() && temp.peek() > curr) {
                input.push(temp.pop());
            }
            temp.push(curr);
        }
        return temp;
    }

    // 3. Write a function to reverse the order of elements in a queue.
    public static void reverseQueue(Queue<Integer> queue) {
        Deque<Integer> stack = new ArrayDeque<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }

    // 4. Implement a priority queue where the smallest element is dequeue first.
    public static PriorityQueue<Integer> createMinPriorityQueue() {
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        minPQ.offer(30);
        minPQ.offer(10);
        minPQ.offer(20);
        return minPQ;
    }

    // 5. Write a function to merge two sorted queues into a single sorted queue.
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new ArrayDeque<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.offer(q1.poll());
            } else {
                merged.offer(q2.poll());
            }
        }
        while (!q1.isEmpty()) merged.offer(q1.poll());
        while (!q2.isEmpty()) merged.offer(q2.poll());
        return merged;
    }

    public static void main(String[] args) {
        System.out.println("Reversed: " + reverseString("hello"));

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(34);
        stack.push(3);
        stack.push(31);
        stack.push(98);
        stack.push(92);
        stack.push(23);
        Deque<Integer> sorted = sortStack(stack);
        System.out.println("Sorted stack (top to bottom): " + sorted);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        reverseQueue(queue);
        System.out.println("Reversed queue: " + queue);

        PriorityQueue<Integer> minPQ = createMinPriorityQueue();
        int smallest = minPQ.poll();
        System.out.println("Smallest dequeued: " + smallest + ", remaining: " + minPQ);

        Queue<Integer> q1 = new ArrayDeque<>();
        q1.offer(1);
        q1.offer(4);
        q1.offer(7);

        Queue<Integer> q2 = new ArrayDeque<>();
        q2.offer(2);
        q2.offer(3);
        q2.offer(8);

        System.out.println("Merged sorted queues: " + mergeSortedQueues(q1, q2));
    }
}