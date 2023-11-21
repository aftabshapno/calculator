package calculator;

/**
 * RevPolishCalc Class for evaluating string expressions.
 * 
 * @author Aftab Shapno.
 * 
 */
public final class RevPolishCalc {

  /**
   * Process reverse polish expression.
   * Return result.
   * 
   * @param what - string expression to be evaluated
   * @return result - evaluated expression
   * @throws InvalidExpression - when a invalid expression is entered
   * @throws BadTypeException - when the data type is invalid
   * @throws EmptyStack - when stack is empty
   */
  public float evaluate(String what) throws InvalidExpression, EmptyStack, BadTypeException {
    NumStack stack = new NumStack(); // variable to store stack contents

    for (String token : what.split("\\s+")) {
      switch (token) {
        case "+":
          stack.push(stack.pop() + stack.pop());
          break;
        case "-":
          stack.push(-stack.pop() + stack.pop());
          break;
        case "*":
          stack.push(stack.pop() * stack.pop());
          break;
        case "/":
          float divisor = stack.pop();
          stack.push(stack.pop() / divisor);
          break;
        default:
          stack.push(Float.parseFloat(token));
          break;
      }
    }
    return stack.pop();
  }
}
