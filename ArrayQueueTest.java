public class ArrayQueueTest 
{
  public static void main(String[] args) {
    ArrayQueue queue = new ArrayQueue(5);
    queue.enqueue(10);
    queue.enqueue(20);
    queue.enqueue(30);
    System.out.println("Front element is: " + queue.peek());
    System.out.println("Dequeued element is: " + queue.dequeue());
    System.out.println("Front element is: " + queue.peek());
  }
  
}
