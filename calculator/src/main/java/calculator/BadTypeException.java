package calculator;

/**
 * Customised exception used to handle invalid input of data types.
 *
 * @author Aftab Shapno.
 * 
 */

public class BadTypeException extends Exception {
  private static final long serialVersionUID = 1L;

  /**
   * Display the system error message as well as a friendly error message.
   */
  public BadTypeException(String errorMessage) {
    super(errorMessage);
    System.out.println("Bad data type detected."); // Error message shown to indicate bad type error
  }

}