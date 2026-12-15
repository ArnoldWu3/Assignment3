package sait.sll.utility;

import java.io.Serializable;
import java.util.Objects;

public class SLL implements LinkedListADT, Serializable {
    private static final long serialVersionUID = 1L;

    private Node head;
    private Node tail;
    private int size;

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public void append(Object data) {
        Node node = new Node(data);

        if (isEmpty()) {
            head = node;
        } else {
            tail.setNext(node);
        }

        tail = node;
        size++;
    }

    @Override
    public void prepend(Object data) {
        Node node = new Node(data);
        node.setNext(head);
        head = node;

        if (isEmpty()) {
            tail = node;
        }

        size++;
    }

    @Override
    public void insert(Object data, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        if (index == 0) {
            prepend(data);
        } else if (index == size) {
            append(data);
        } else {
            Node previous = nodeAt(index - 1);
            Node node = new Node(data);
            node.setNext(previous.getNext());
            previous.setNext(node);
            size++;
        }
    }

    @Override
    public void replace(Object data, int index) {
        nodeAt(index).setData(data);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void delete(int index) {
        checkIndex(index);

        if (index == 0) {
            head = head.getNext();
            if (head == null) {
                tail = null;
            }
        } else {
            Node previous = nodeAt(index - 1);
            previous.setNext(previous.getNext().getNext());
            if (index == size - 1) {
                tail = previous;
            }
        }

        size--;
    }

    @Override
    public Object retrieve(int index) {
        return nodeAt(index).getData();
    }

    @Override
    public int indexOf(Object data) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (Objects.equals(current.getData(), data)) {
                return index;
            }

            current = current.getNext();
            index++;
        }

        return -1;
    }

    @Override
    public boolean contains(Object data) {
        return indexOf(data) >= 0;
    }

    private Node nodeAt(int index) {
        checkIndex(index);
        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }

        return current;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }
}
