public class LinkedListQueueTest 
{
  public static void main(String[] args) {
    LinkedListQueue queue = new LinkedListQueue();
    queue.enqueue(10);
    queue.enqueue(20);
    queue.enqueue(30);
    System.out.println("Front element is: " + queue.peek());
    System.out.println("Dequeued element is: " + queue.dequeue());
    System.out.println("Front element is: " + queue.peek());
  }
}
