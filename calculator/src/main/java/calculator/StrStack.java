package calculator;

/**
 * StrStack class for handling the input string expressions. 
 * Provides a facade to hide details of the stack operation.
 *
 * @author Aftab Shapno
 */

public class StrStack {
  Stack stack = new Stack();

  /**
   * Method invokes push operation of Stack class.
   *
   * @param str of type String.
   */
  public void push(String str) {
    stack.push(new Entry(str));
  }

  /**
   * Method invokes pop operation of Stack class.
   * Removes a string from the top of the stack.
   *
   * @return String from top of the stack
   * @throws EmptyStack if stack is empty
   * @throws BadTypeException raised when the data is of incorrect type.
   */
  public String pop() throws BadTypeException, EmptyStack {
    return stack.pop().getString(); // converts returned value to string
  }

  /**
   * Method to check if stack is empty.
   *
   * @return true if the stack is empty
   */
  public boolean isEmpty() {
    return stack.size() == 0; // check size of the stack (to ensure it is 0)
  }

  /**
   * Method to access Stack class directly.
   *
   * @return strStack pointer to current stack.
   */
  public Stack getStack() {
    return stack;
  }

}