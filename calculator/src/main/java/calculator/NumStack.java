package calculator;


/**
 * NumStack class for evaluating expressions.
 *
 * @author Aftab Shapno
 *
 */

public class NumStack {
  Stack numStack = new Stack();

  /**
   * Push method places a value on top of stack.
   *
   * @param i float.
   */
  public void push(float i) {
    numStack.push(new Entry(i)); // value of i is placed on the stack
  }

  /**
   * Pop method to remove value from the top of stack.
   *
   * @return float value at top of stack
   * @throws BadTypeException when data of incorrect type is used
   */
  public float pop() throws EmptyStack, BadTypeException {
    return numStack.pop().getValue();
  }

  /**
   * Check if stack is empty.
   *
   * @return true if the stack is empty
   */
  public boolean isEmpty() {
    return numStack.size() == 0; // check if stack size is 0, i.e. empty
  }

  /**
   * Access the Stack class directly.
   *
   * @return numStack pointer to the current stack
   */
  public Stack getStack() {
    return numStack;
  }

}