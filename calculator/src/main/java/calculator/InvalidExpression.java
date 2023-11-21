package calculator;

/**
 * Exception class to handle invalid expressions.
 *
 * @author Aftab Shapno
 */
public class InvalidExpression extends Exception {

  private static final long serialVersionUID = 1L;

  /**
   * Constructor for handling invalid expression entries.
   *
   * @param errorMessage is passed to the superclass constructor
   */
  public InvalidExpression(String errorMessage) {
    super(errorMessage);
  }

}
