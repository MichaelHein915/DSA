import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A simple singly linked list implementation using 1-based indexing for positions.
 *
 * @param <T> element type
 */
public class MyLinkedList<T> implements ListInterface<T> {
    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E data) { this.data = data; }
    }

    private Node<T> head;
    private int size;

    @Override
    public void add(T newEntry) {
        Node<T> newNode = new Node<>(newEntry);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> tail = head;
            while (tail.next != null) {
                tail = tail.next;
            }
            tail.next = newNode;
        }
        size++;
    }

    @Override
    public void add(int newPosition, T newEntry) {
        validatePositionForInsert(newPosition);
        Node<T> newNode = new Node<>(newEntry);
        if (newPosition == 1) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> prev = nodeAt(newPosition - 1);
            newNode.next = prev.next;
            prev.next = newNode;
        }
        size++;
    }

    @Override
    public T remove(int givenPosition) {
        validateExistingPosition(givenPosition);
        if (givenPosition == 1) {
            T value = head.data;
            head = head.next;
            size--;
            return value;
        }
        Node<T> prev = nodeAt(givenPosition - 1);
        Node<T> target = prev.next;
        prev.next = target.next;
        size--;
        return target.data;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public T replace(int givenPosition, T newEntry) {
        validateExistingPosition(givenPosition);
        Node<T> node = nodeAt(givenPosition);
        T old = node.data;
        node.data = newEntry;
        return old;
    }

    @Override
    public T getEntry(int givenPosition) {
        validateExistingPosition(givenPosition);
        return nodeAt(givenPosition).data;
    }

    @Override
    public T[] toArray() {
        @SuppressWarnings("unchecked")
        T[] array = (T[]) new Object[size];
        int index = 0;
        Node<T> current = head;
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        return array;
    }

    @Override
    public boolean contains(T anEntry) {
        Node<T> current = head;
        while (current != null) {
            if (Objects.equals(current.data, anEntry)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public int getLength() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    private void validatePositionForInsert(int position) {
        // valid positions: 1..size+1
        if (position < 1 || position > size + 1) {
            throw new IndexOutOfBoundsException("Position out of range: " + position);
        }
    }

    private void validateExistingPosition(int position) {
        // valid positions: 1..size
        if (position < 1 || position > size) {
            throw new IndexOutOfBoundsException("Position out of range: " + position);
        }
    }

    private Node<T> nodeAt(int position) {
        Node<T> current = head;
        for (int i = 1; i < position; i++) {
            current = current.next;
        }
        return current;
    }
}
