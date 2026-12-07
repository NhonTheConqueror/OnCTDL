package Container;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Stack_queue {

    public static void main(String[] args) {
        // 1. STACK (LIFO) dùng ArrayDeque
        Deque<String> stack = new ArrayDeque<>();
        stack.push("Trang 1");
        stack.push("Trang 2");
        stack.push("Trang 3");
        System.out.println("Stack peek (dinh): " + stack.peek()); // Trang 3
        while (!stack.isEmpty()) {
            System.out.println("Stack pop: " + stack.pop()); // Trang 3 -> Trang 2 -> Trang 1
        }

        // 2. QUEUE (FIFO) dùng LinkedList hoặc ArrayDeque
        Queue<String> queue = new LinkedList<>();
        queue.offer("Khach A");
        queue.offer("Khach B");
        queue.offer("Khach C");
        System.out.println("\nQueue peek (dau hang): " + queue.peek()); // Khach A
        while (!queue.isEmpty()) {
            System.out.println("Queue poll: " + queue.poll()); // Khach A -> Khach B -> Khach C
        }

        // 3. PRIORITY QUEUE - Min-Heap (nho nhat ra truoc)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(30);
        minHeap.offer(20);
        System.out.println("\nMinHeap peek: " + minHeap.peek()); // 10
        System.out.print("MinHeap lay ra theo thu tu: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " "); // 10 20 30 40
        }
        System.out.println();

        // 4. PRIORITY QUEUE - Max-Heap (lon nhat ra truoc) voi Comparator
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.offer(40);
        maxHeap.offer(10);
        maxHeap.offer(30);
        maxHeap.offer(20);
        System.out.print("MaxHeap lay ra theo thu tu: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " "); // 40 30 20 10
        }
        System.out.println();
    }
}
