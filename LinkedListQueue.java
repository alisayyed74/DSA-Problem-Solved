import java.util.NoSuchElementException;

public class LinkedListQueue {
    class Node {
        int element;
        Node next;

        Node(int element) {
            this.element = element;
            this.next = null;
        }
    }

    private int size;
    private Node front;
    private Node rear;

    public LinkedListQueue() {
        size = 0;
        front = null;
        rear = null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(int element) {
        Node newNode = new Node(element);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        int data = front.element;
        front = front.next;
        size--;
        if (isEmpty()) {  // agar queue empty ho gaya to rear bhi null ho jaye
            rear = null;
        }
        return data;
    }

    public int peek() 
    {
        if (isEmpty()) 
        {
            throw new NoSuchElementException("Queue is empty");
        }
        return front.element;
    }
    public void display()
     {
        if (isEmpty()) 
        {
            System.out.println("Queue is empty");
            return;
        }
        Node temp = front;
        System.out.print("Queue: ");
        while (temp != null) {
            System.out.print(temp.element + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
