package application;

import calculator.CalcType;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * Ascii View.
 *
 * @author Aftab Shapno (adapted from Dave Cohen's code)
 *
 */
public class AsciiView implements ViewInterface {
  private String expression; // variable to store entry as a String
  private String answer;

  Observer calc = null;
  Consumer<CalcType> changeType = null;

  /**
   * Menu which takes in input from the user.
   */
  public void menu() {
    Scanner s = new Scanner(System.in);
    boolean finished = false;
    help();

    // order of checks is important because hasNext blocks
    while (!finished && s.hasNext()) {
      String t = s.nextLine();
      switch (t.charAt(0)) {
        case 'C':
        case 'c':
          if (calc != null) {
            calc.notifyObservers();
          }
          break;
        case 'I':
        case 'i':
          if (changeType != null) {
            changeType.accept(CalcType.INFIX);
          }
          break;
        case 'R':
        case 'r':
          if (changeType != null) {
            changeType.accept(CalcType.REVERSEPOLISH);
          }
          break;
        case '?':
          expression = t.substring(1);
          System.out.println("Question set to: " + expression);
          break;
        case 'Q':
        case 'q':
          System.out.println("Good Bye");
          finished = true;
          break;
        default:
          System.out.print("Invalid input.\n\n");
          help();
      }
    }
    s.close();
  }

  /**
   * User instructions.
   */
  private void help() {
    System.out.println("Use one of the following:");
    System.out.println("  ?Expression - to set expression (include spaces between operators)");
    System.out.println("  R - to change to Reverse Polish");
    System.out.println("  I - to change to Infix");
    System.out.println("  C - to calculate");
    System.out.println("  Q - to exit");
  }

  /**
   * Adds calculate button observer.
   *
   * @param f - the observed button state
   */
  public void addCalcObserver(Observer f) {
    calc = f;
  }

  /**
   * Adds type of observer.
   *
   * @param l - the observed calculator type state
   */
  public void addTypeObserver(Consumer<CalcType> l) {
    changeType = l;
  }

  /**
   * Gets the desired expression.
   *
   * @return expression
   */
  public String getExpression() {
    return expression;
  }

  /**
   * Gets the answer.
   *
   * @return value as a string
   */
  public String getAnswer() {
    return answer;
  }

  /**
   * Prints the answer of the calculation to console.
   *
   * @param ans - the result of the calculation
   */
  public void setAnswer(String ans) {
    answer = ans;
    System.out.println(ans);
  }

  /**
   * Prints error message.
   *
   * @param err - error message
   */
  public void setError(String err) {
    System.out.println(err);
  }

  /**
   * Prints the mode of the calculator.
   *
   * @param mode - the selected mode
   */
  public void setMode(String mode) {
    System.out.println(mode);
  }

}