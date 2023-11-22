package application;

import calculator.CalcType;
import java.util.function.Consumer;

/**
 * ViewInterface for the following views.
 * - GUI view.
 * - ASCII view.
 *
 * @author Aftab Shapno
 *
 */

public interface ViewInterface {

  /**
   * Set answer.
   *
   * @param str - of type String
   */
  public void setAnswer(String str);

  /**
   * Set mode.
   *
   * @param calcMode - of type String
   */
  public void setMode(String calcMode);

  /**
   * Set error.
   *
   * @param err - of type String
   */
  public void setError(String err);

  /**
   * Get expression.
   *
   * @return - expression
   */
  public String getExpression();

  /**
   * Add Calculator Observer.
   *
   * @param f - of type observer
   */
  public void addCalcObserver(Observer f);

  /**
   * Add observer type.
   *
   * @param l - l
   */
  public void addTypeObserver(Consumer<CalcType> l);

}
