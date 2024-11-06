/**
 * Algorithm:
 * 1. Define the {@code StackNode} class with a generic type {@code T}.
 * 2. Declare two private fields: {@code info} (data) and {@code link} (reference to next node).
 * 3. Constructor initializes both fields to {@code null}.
 * 4. Define {@code setInfo(T info)} to set the {@code info} field.
 * 5. Define {@code getInfo()} to return the {@code info} field.
 * 6. Define {@code setLink(StackNode<T> link)} to set the {@code link} field.
 * 7. Define {@code getLink()} to return the {@code link} field (next node).
 */

/**
 * {@code StackNode} is a class representing a stack node reference with details such as info and link.
 */
public class StackNode<T> {
    private T info;
    private StackNode<T> link;
    /**
     * Constructor to initialize info and link values to null.
     */
    public StackNode(){
        info = null;
        link = null;
    }
    /**
     * Sets the info value.
     *
     * @param info The data to be inserted into the stack.
     */
    public void setInfo(T info) {
        this.info = info;
    }
    /**
     * Returns the info value of the stack.
     *
     * @return the info value.
     */
    public T getInfo() {
        return info;
    }
    /**
     * Sets the link value
     *
     * @param link The stack node to succeed the current node.
     */
    public void setLink(StackNode<T> link) {
        this.link = link;
    }
    /**
     * Returns the next stack node.
     *
     * @return the link value.
     */
    public StackNode<T> getLink(){
        return link;
    }
}
