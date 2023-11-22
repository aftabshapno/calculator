package application;

import calculator.BadTypeException;
import calculator.CalcType;
import calculator.EmptyStack;
import calculator.InvalidExpression;

/**
 * Controller.
 *
 * @author Aftab Shapno.
 */

public class CalcController {

  CalcModel calcModel = CalcModel.getInstance(); // Retrieves instance of CalcModel
  ViewInterface myView = null;

  boolean isInfix;

  /**
   * Constructor to initialise the controller object.
   * Adds observers to view.
   *
   * @param view - of type ViewInterface
   */
  public CalcController(ViewInterface view) {
    myView = view;
    // expression to add button observer of the calculator
    view.addCalcObserver(() -> {
      calculate();
    });
    // adds calculator type observer
    view.addTypeObserver(this::caclulatorType);
  }

  /**
   * Calls evaluate() method and sets answer label to the evaluated expression.
   *
   * @throws InvalidExpressionException if an invalid expression is entered
   * @throws BadTypeException if type is invalid
   * @throws EmptyStack if stack is empty
   */
  public void calculate() {
    float value;
    try {
      // Calls evaluate() method from CalcModel
      // Evaluates the expression
      value = calcModel.evaluate(myView.getExpression(), isInfix);
      myView.setAnswer(String.valueOf(value)); // converts to string
      myView.setError("");  // no error displayed
    } catch (InvalidExpression | BadTypeException | EmptyStack 
        | NumberFormatException | NullPointerException e) {
      myView.setError("Invalid input."); // sets error label
      myView.setAnswer(""); // resets the answer label if an error has occurred
    }
  }

  /**
   * Determines the calculator type for an expression.
   *
   * @param t - type CalcType
   */
  public void caclulatorType(CalcType t) {
    if (t == CalcType.INFIX) {
      isInfix = true;
      myView.setMode("Infix ");
    } else {
      isInfix = false;
      myView.setMode("Reverse Polish ");
    }
  }
}