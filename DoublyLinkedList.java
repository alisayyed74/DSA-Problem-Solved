public class DoublyLinkedList {
   class Node{
       int data;
       Node next;
       Node prev;
   }

   private Node head;
   private Node tail;

   public DoublyLinkedList() {
       head = null;
       tail = null;
   }

   public boolean isEmpty() {
       return head == null;
   }

   public void insertAtHead(int data) {
       Node newNode = new Node();
       newNode.data = data;
       newNode.next = head;
       newNode.prev = null;
       if (head != null) {
           head.prev = newNode;
       }
       head = newNode;
       if (tail == null) {
           tail = newNode;
       }
   }

   public void insertAtTail(int data) {
       Node newNode = new Node();
       newNode.data = data;
       newNode.next = null;
       newNode.prev = tail;
       if (tail != null) {
           tail.next = newNode;
       }
       tail = newNode;
       if (head == null) {
           head = newNode;
       }
   }

   public void deleteNode(Node node) {
       if (node == null) {
           return;
       }
       if (node == head) {
           head = node.next;
       }
       if (node == tail) {
           tail = node.prev;
       }
       if (node.prev != null) {
           node.prev.next = node.next;
       }
       if (node.next != null) {
           node.next.prev = node.prev;
       }
   }

   public void displayForward() {
       Node current = head;
       while (current != null) {
           System.out.print(current.data + " ");
           current = current.next;
       }
       System.out.println();
   }

   public void displayBackward() {
       Node current = tail;
       while (current != null) {
           System.out.print(current.data + " ");
           current = current.prev;
       }
       System.out.println();
   }
}
