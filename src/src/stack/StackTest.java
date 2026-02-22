package stack;
/**
 * Test class for the generic Stack.
 * - Integer stack
 * - String stack
 * - Normal operations
 * - Exception handling
 */
public class StackTest {
    public static void main(String[] args) {

        // TEST 1: Integer Stack
        System.out.println("Testing Integer Stack:");

        Stack<Integer> numberStack = new Stack<>(3);

        try {
            numberStack.push(10);
            numberStack.push(20);
            numberStack.push(30);

            System.out.println("Stack content: " + numberStack.list());
            System.out.println("Peek: " + numberStack.peek());
            System.out.println("Pop: " + numberStack.pop());

            numberStack.push(40);
            numberStack.push(50); // triggers StackFullException

        } catch (StackFullException e) {
            System.out.println("StackFullException caught: " + e.getMessage());
        } catch (StackEmptyException e) {
            System.out.println("StackEmptyException caught: " + e.getMessage());
        }
        System.out.println();

        // TEST 2: String Stack

        System.out.println("Testing String Stack:");
        Stack<String> textStack = new Stack<>(2);

        try {
            textStack.push("Hello");
            textStack.push("World");
            textStack.push("Java"); // Full

        } catch (StackFullException e) {
            System.out.println("StackFullException caught: " + e.getMessage());
        }

        try {
            textStack.pop();
            textStack.pop();
            textStack.pop(); // Empty

        } catch (StackEmptyException e) {
            System.out.println("StackEmptyException caught: " + e.getMessage());
        }
    }
}
