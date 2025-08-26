public class StackLinkedListTest {
  public static void main(String[] args) {
    StackLinkedList stack = new StackLinkedList();
    stack.push(10);
    stack.push(20);
    stack.push(30);
    stack.push(40);
    System.out.println("Top element is: " + stack.peek());
    System.out.println("Popped element is: " + stack.pop());
    System.out.println("Top element is: " + stack.peek());
  }
}
