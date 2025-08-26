public class DoublyLinkedListTest {
  public static void main(String[] args) {
    DoublyLinkedList dll = new DoublyLinkedList();
    dll.insertAtHead(10);
    dll.insertAtHead(20);
    dll.insertAtTail(5);
    dll.insertAtTail(1);
    dll.insertAtHead(100);
    dll.displayForward();
    dll.displayBackward();
  }
  
}
