package com.acueductos;

import com.acueductos.datastructures.*;

public class TestDataStructures {
    public static void main(String[] args) {
        // Test MyArrayList
        MyArrayList<String> list = new MyArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        System.out.println("ArrayList size: " + list.size());
        System.out.println("ArrayList get(1): " + list.get(1));
        list.remove(1);
        System.out.println("After remove, size: " + list.size());

        // Test MyLinkedList
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        System.out.println("LinkedList size: " + linkedList.size());
        linkedList.remove(1);
        System.out.println("After remove, size: " + linkedList.size());

        // Test MyStack
        MyStack<String> stack = new MyStack<>();
        stack.push("X");
        stack.push("Y");
        System.out.println("Stack peek: " + stack.peek());
        System.out.println("Stack pop: " + stack.pop());
        System.out.println("Stack size: " + stack.size());

        // Test MyQueue
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("P");
        queue.enqueue("Q");
        System.out.println("Queue peek: " + queue.peek());
        System.out.println("Queue dequeue: " + queue.dequeue());
        System.out.println("Queue size: " + queue.size());

        System.out.println("Data structures test completed successfully!");
    }
}
