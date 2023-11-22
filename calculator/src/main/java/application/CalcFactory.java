package application;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

/**
 * Factory for returning a view.
 *
 * @author Aftab Shapno
 *
 */

public class CalcFactory {
  static FXMLLoader loader;
  static Parent root = null;

  /**
   * Creates instance of the factory.
   */
  public CalcFactory() {
  }

  /**
   * Returns either: GUIview or ASCIIview.
   *
   * @return - instance of the view depending on active view
   * @throws IOException - if there is a problem with I/O
   */
  public ViewInterface getView(boolean ascii) throws IOException {

    if (System.console() != null) { // if console is available
      ascii = true;
    }

    if (ascii) {
      return new AsciiView();
    } else {
      loader = new FXMLLoader(application.ModelViewControllerDriver
        .class.getResource("Calculator.fxml"));
      root = loader.load();
      return loader.getController();
    }
  }

  /**
   * Returns the root.
   *
   * @return root - type Parent
   */
  public Parent getRoot() {
    return root;
  }

}
