// Interface defining the basic operations for both Stack and Queue
interface DataStructure {
    void push(int element);  // For Stack: Pushes an element onto the stack
    int pop();               // For Stack: Removes and returns the top element
    void enqueue(int element); // For Queue: Adds an element to the queue
    int dequeue();           // For Queue: Removes and returns the front element
    int peek();              // For both: Returns the top/front element without removing it
}

// Implementation of Stack using Array
class Stack implements DataStructure {
    private int[] stackArray;
    private int top;
    private int capacity;

    // Constructor to initialize the stack with a given capacity
    public Stack(int size) {
        stackArray = new int[size];
        capacity = size;
        top = -1;
    }

    @Override
    public void push(int element) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow");
        } else {
            stackArray[++top] = element;
        }
    }

    @Override
    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        } else {
            return stackArray[top--];
        }
    }

    @Override
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        } else {
            return stackArray[top];
        }
    }

    // Not used in Stack
    @Override
    public void enqueue(int element) {
        // Not applicable for Stack
    }

    // Not used in Stack
    @Override
    public int dequeue() {
        // Not applicable for Stack
        return -1;
    }
}

// Implementation of Queue using Array
class Queue implements DataStructure {
    private int[] queueArray;
    private int front;
    private int rear;
    private int capacity;

    // Constructor to initialize the queue with a given capacity
    public Queue(int size) {
        queueArray = new int[size];
        capacity = size;
        front = -1;
        rear = -1;
    }

    @Override
    public void enqueue(int element) {
        if (rear == capacity - 1) {
            System.out.println("Queue Overflow");
        } else {
            if (front == -1) front = 0;
            queueArray[++rear] = element;
        }
    }

    @Override
    public int dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return -1;
        } else {
            return queueArray[front++];
        }
    }

    @Override
    public int peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        } else {
            return queueArray[front];
        }
    }

    // Not used in Queue
    @Override
    public void push(int element) {
        // Not applicable for Queue
    }

    // Not used in Queue
    @Override
    public int pop() {
        // Not applicable for Queue
        return -1;
    }
}

// Main class to test Stack and Queue implementations
public class Array {

    public static void main(String[] args) {
        // Stack operations
        DataStructure stack = new Stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack peek: " + stack.peek());
        System.out.println("Stack pop: " + stack.pop());
        System.out.println("Stack peek after pop: " + stack.peek());

        // Queue operations
        DataStructure queue = new Queue(5);
        queue.enqueue(100);
        queue.enqueue(200);
        queue.enqueue(300);
        System.out.println("Queue peek: " + queue.peek());
        System.out.println("Queue dequeue: " + queue.dequeue());
        System.out.println("Queue peek after dequeue: " + queue.peek());
    }
}
