package calculator;

/** 
 * Custom exception for when the stack is empty.
 *
 * @author Aftab Shapno.
 * 
 */

public class EmptyStack extends Exception {
  private static final long serialVersionUID = 1L;

  /**
   * Exception handler for empty stack.
   *
   * @param errorMessage text to inform the user of the stack error.
   * 
   */
  public EmptyStack(String errorMessage) {
    super(errorMessage);
      
  }

}