public class ArrayQueue 
{
  private int[] queue;
  private int front;
  private int rear;
  private int capacity;
  private int size;

  public ArrayQueue(int capacity) {
      this.capacity = capacity;
      queue = new int[capacity];
      front = 0;
      rear = -1;
      size = 0;
  }
  public ArrayQueue() {
      this(5); 
  }

  public boolean isEmpty() {
      return size == 0;
  }

  public boolean isFull() {
      return size == capacity;
  }

  public boolean enqueue(int item) {
      if (isFull()) {
          System.out.println("Queue is full");
          return false;
      }
      rear = (rear + 1) % capacity;
      queue[rear] = item;
      size++;
      return true;
  }

  public Integer dequeue() {
      if (isEmpty()) {
          System.out.println("Queue is empty");
          return null;
      }
      int item = queue[front];
      front = (front + 1) % capacity;
      size--;
      return item;
  }

  public Integer peek() {
      if (isEmpty()) {
          System.out.println("Queue is empty");
          return null;
      }
      return queue[front];
  }
}
