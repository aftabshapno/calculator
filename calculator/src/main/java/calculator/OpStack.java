package calculator;

/**
 * OpStack class.
 * Handles math operators.
 * Provides a facade to hide stack operation details.
 *
 * @author Aftab Shapno
 *
 */

public class OpStack {
  Stack opStack = new Stack();

  /**
   * Push method to call push operation of Stack class.
   * This will add an entry.
   *
   * @param s of type Symbol
   */
  public void push(Symbol s) {
    opStack.push(new Entry(s)); // push the value of symbol s onto top of stack
  }

  /**
   * Pop method to remove entry from top of the stack and return the symbol.
   *
   * @return Symbol popped from top of stack
   * @throws BadTypeException raised when data of incorrect type
   */
  public Symbol pop() throws EmptyStack, BadTypeException {
    return opStack.pop().getSymbol();
  }


  /**
   * Method to return ordinal value of symbol from top of stack.
   *
   * @return ordinal which is of type integer
   * @throws EmptyStack if stack empty
   */
  public int getTopOrdinal() throws BadTypeException, EmptyStack {
    if (opStack.top() != null) {
      return opStack.top().getSymbol().ordinal();
    } else {
      return -1;
    }
  }

  /**
   * Access Stack object.
   *
   * @return opStack pointer to the current stack
   */
  public Stack getStack() {
    return opStack;
  }
  
  /**
   * Checks if stack is empty.
   *
   * @return true if stack is empty
   */
  public boolean isEmpty() {
    return opStack.size() == 0; // check if size of stack is 0 (for empty stack)
  }

}
