package stack;
/**
 * A generic Stack implementation based on an array.
 * The stack follows the LIFO principle
 * (Last In, First Out).
 * @param <T> The type of elements stored in the stack.
 */
public class Stack<T> {

    private Object[] elements;
    private int top;
    private int capacity;
    /**
     * Default constructor.
     * Creates a stack with default capacity of 10.
     */
    public Stack() {
        this.capacity = 10;
        this.elements = new Object[capacity];
        this.top = 0;
    }
    /**
     * Constructor with custom capacity.
     * @param capacity The maximum number of elements.
     */
    public Stack(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.top = 0;
    }
    /**
     * Pushes an element onto the stack.
     * @param element The element to push.
     * @throws StackFullException If the stack is full.
     */
    public void push(T element) throws StackFullException {
        if (top == capacity) {
            throw new StackFullException("Stack is full.");
        }
        elements[top] = element;
        top++;
    }
    /**
     * Removes and returns the top element.
     * @return The removed element.
     * @throws StackEmptyException If the stack is empty.
     */
    public T pop() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }
        top--;
        @SuppressWarnings("unchecked")
        T element = (T) elements[top];
        elements[top] = null;
        return element;
    }
    /**
     * Returns the top element without removing it.
     * @return The top element.
     * @throws StackEmptyException If the stack is empty.
     */
    public T peek() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }
        @SuppressWarnings("unchecked")
        T element = (T) elements[top - 1];  // Recast required
        return element;
    }
    /**
     * Returns all elements of the stack as a single string.
     * Elements are separated by ";".
     * @return A string representation of the stack.
     */
    public String list() {
        String result = "";
        for (int i = 0; i < top; i++) {
            result += elements[i];
            if (i < top - 1) {
                result += ";";
            }
        }
        return result;
    }
    /**
     * Returns true if stack is empty.
     */
    public boolean isEmpty() {
        return top == 0;
    }
    /**
     * Returns true if stack is full.
     */
    public boolean isFull() {
        return top == capacity;
    }
}
