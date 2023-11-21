package calculator;

/**
 * Evaluation of string expressions.
 *
 * @author Aftab Shapno
 * 
 */
public interface Calculator {

  /**
   * Abstract method to evaluate string expressions.
   *
   * @param what (type String)
   * @return result of calculation (float)
   * @throws InvalidExpression when an invalid expression is passed
   */
  public float evaluate(String what) throws InvalidExpression;

}
