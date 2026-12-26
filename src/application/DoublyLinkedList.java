package application;

public class DoublyLinkedList<T extends Comparable<T>> {

    private Node<T> dummy;
    private int size;

    public DoublyLinkedList() {
       
        dummy = new Node<>(null);

      
        dummy.next = dummy;
        dummy.prev = dummy;

        size = 0;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    
    public Node<T> getFirstNode() {
        if (isEmpty()) {
            return null;
        }
        return dummy.next;
    }

  
    public Node<T> getLastNode() {
        if (isEmpty()) {
            return null;
        }
        return dummy.prev;
    }

    public Node<T> getDummy() {
        return dummy;
    }

  
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        Node<T> last = dummy.prev;

        newNode.next = dummy;
        newNode.prev = last;

        last.next = newNode;
        dummy.prev = newNode;

        size++;
    }

    public void delete(Node<T> node) {
        if (node == null || node == dummy) {
            return;
        }

        node.prev.next = node.next;
        node.next.prev = node.prev;

        node.next = null;
        node.prev = null;

        size--;
    }

  
    public void insertAtFirst(T data) {
        Node<T> newNode = new Node<>(data);
        Node<T> first = dummy.next;

        newNode.next = first;
        newNode.prev = dummy;

        dummy.next = newNode;
        first.prev = newNode;

        size++;
    }

    public void insertAtLast(T data) {
        add(data); 
    }
}