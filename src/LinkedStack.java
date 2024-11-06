/**
 * Algorithm:
 * 1. Define the {@code LinkedStack} class implementing {@code Stack<T>}.
 * 2. Declare {@code top} (reference to top node) and {@code stackSize} (size tracker).
 * 3. Implement {@code size()}: Return the value of {@code stackSize}.
 * 4. Implement {@code isEmpty()}: Return {@code true} if {@code top} is {@code null}, otherwise {@code false}.
 * 5. Implement {@code peek()}: Throw {@code StackException} if empty, otherwise return {@code top.getInfo()}.
 * 6. Implement {@code pop()}: Throw {@code StackException} if empty, update {@code top}, decrement {@code stackSize}, return removed node’s info.
 * 7. Implement {@code push(T item)}: Create new node, link it to the current top, update top, increment {@code stackSize}.
 * 8. Implement {@code toString()}: Traverse stack, build a string of node info values.
 */

/**
 * The {@code LinkedStack} class represents a stack reference with stack node value top and int stackSize.
 */
public class LinkedStack<T> implements Stack<T> {
    private StackNode<T> top;
    private int stackSize = 0;
    /**
     * Returns int value for stack size.
     *
     * @return stack size.
     */
    @Override
    public int size() {
        return stackSize;
    }

    /**
     * Checks if stack is empty.
     *
     * @return boolean value of top == null;
     */
    @Override
    public boolean isEmpty() {
        return top == null;
    }
    /**
     * Returns the info value of the top node without removing it.
     *
     * @return info of top stackNode.
     * @throws StackException if stack is empty.
     */
    @Override
    public T peek() throws StackException {
        if (isEmpty())
            throw new StackException("Stack is empty.");
        return top.getInfo();
    }
    /**
     * Removes the top node and returns its info value.
     *
     * @return info of top stackNode.
     * @throws StackException if stack is empty.
     */
    @Override
    public T pop() throws StackException {
        StackNode<T> temp;
        if (isEmpty())
            throw new StackException("Stack underflow.");
        temp = top;
        top = top.getLink();
        stackSize--;
        return temp.getInfo();
    }
    /**
     * Adds a new element to the stack and sets the new stackNode as top.
     *
     * @param item the value of the new stackNode to be added.
     */
    @Override
    public void push(T item) {
        StackNode<T> newNode = new StackNode<>();
        newNode.setInfo(item);
        newNode.setLink(top);
        top = newNode;
        stackSize++;
    }

    /**
     * Returns a list of the info values of the stack in a String format.
     *
     * @return the string of info values.
     */
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        StackNode<T> current = top;
        while (current != null){
            sb.append(current.getInfo());
            if (current.getLink() != null)
                sb.append(", ");
            current = current.getLink();
        }
        sb.append("]");
        return sb.toString();
    }
}
