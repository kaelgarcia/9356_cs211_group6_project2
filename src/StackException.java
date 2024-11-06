/**
 * Algorithm:
 * 1. Define the {@code StackException} class extending {@code RuntimeException}.
 * 2. Create a constructor that takes an error message as a {@code String} parameter.
 * 3. Call the superclass {@code RuntimeException} constructor, passing the error message.
 * 4. The exception is thrown when operations like pop or peek are attempted on an empty or full stack.
 */

/**
 * {@code StackException} is a custom exception class for handling cases where a stack is empty or full
 * (for static cases). This exception is thrown when an attempt is made to pop or peek at the stack while
 * no prior element is pushed into the stack.
 */
public class StackException extends RuntimeException{
    public StackException(String errorMessage){

        super(errorMessage);

    }

}