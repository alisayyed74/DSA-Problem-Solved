public class Stack 
{
  private int[] elements;
  private int size;
  private int top;
  public Stack(int capacity) {
      elements = new int[capacity];
      size = capacity;
      top = -1;
  }
  public Stack() {
      this(10); 
  }
  public void push(int element) {
      if (top == size - 1) {
          System.out.println("Stack is full");
          return;
      }
      elements[++top] = element;
  }

  public int pop() {
      if (top == -1) {
          System.out.println("Stack is empty");
          return -1;
      }
      return elements[top--];
  }

  public int peek() {
      if (top == -1) {
          System.out.println("Stack is empty");
          return -1;
      }
      return elements[top];
  }
  
}
