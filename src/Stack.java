/**
 * Algorithm:
 * 1. Define the {@code Stack} interface with a generic type {@code T}.
 * 2. Declare the following methods:
 *    - {@code size()}: Returns the number of elements in the stack.
 *    - {@code isEmpty()}: Checks if the stack is empty and returns a boolean.
 *    - {@code peek()}: Returns the top element without removing it, throws {@code StackException} if the stack is empty.
 *    - {@code pop()}: Removes and returns the top element, throws {@code StackException} if the stack is empty.
 *    - {@code push(T item)}: Adds a new element to the top of the stack, throws {@code StackException} if the stack is full (in static cases).
 */

/**
 * The {@code Stack} is an interface with common stack methods.
 *
 * @param <T> The data type to be stored in the stack.
 */
public interface Stack<T>{
    public int size(); /* returns the size of the stack */
    public boolean isEmpty(); /* checks if empty */
    public T peek() throws StackException;
    public T pop() throws StackException;
    public void push(T item) throws StackException;
}
