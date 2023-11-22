package application;

/**
 * Interface Observer.
 *
 * @author Dave Cohen
 */
@FunctionalInterface
public interface Observer {
  /**
   * Method to notify observers.
   */
  public void notifyObservers();
}
