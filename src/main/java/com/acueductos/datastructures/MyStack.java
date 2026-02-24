package com.acueductos.datastructures;

public class MyStack<E> {
    private MyLinkedList<E> list = new MyLinkedList<>();

    public void push(E element) {
        list.addFirst(element);
    }

    public E pop() {
        return list.removeFirst();
    }

    public E peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        return list.get(0);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }
}
