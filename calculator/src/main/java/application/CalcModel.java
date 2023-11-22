package application;

import calculator.BadTypeException;
import calculator.EmptyStack;
import calculator.InvalidExpression;
import calculator.RevPolishCalc;
import calculator.StandardCalc;

/**
 * Uses a singleton design pattern to help prevent the creation of multiple instances.
 *
 * @author Aftab Shapno
 *
 */
public final class CalcModel {
  private static CalcModel instance = null; // instance of CalcModel
  StandardCalc standardCalc = new StandardCalc(); // instance of StandardCalc
  RevPolishCalc revPolishCalc = new RevPolishCalc(); // instance of RevPolishCalc

  /**
   * Returns instance of CalcModel.
   *
   * @return instance of CalcModel
   */
  public static CalcModel getInstance() {
    if (instance == null) {
      instance = new CalcModel();
    }
    return instance;
  }

  /**
   * Calls evaluate() in standardCalc or revPolishCalc class.
   *
   * @param expr - expression of type String
   * @param infix - of data type Boolean representing the calculator type
   * @return result of the calculation of data type float
   * @throws InvalidExpression when expression is invalid
   * @throws BadTypeException when type is invalid
   * @throws EmptyStack when stack is empty
   */
  public float evaluate(String expr, boolean infix)
      throws InvalidExpression, BadTypeException, EmptyStack {
    if (infix) {
      return standardCalc.evaluate(expr);
    } else {
      return revPolishCalc.evaluate(expr);
    }
  }

}
