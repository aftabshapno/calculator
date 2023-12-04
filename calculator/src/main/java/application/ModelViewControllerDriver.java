package application;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Calculator Program.
 *
 * @author Aftab Shapno (Adapted from Dave Cohen's code)
 *
 */
public class ModelViewControllerDriver extends Application {
  static Parent root;

  /**
   * Calculator program entry point.
   *
   * @param args - command line parameters for the application
   * @throws IOException - if an Input/Output exception occurs
   */
  public static void main(String[] args) throws IOException {
    final ViewInterface view; // creates view interface
    Boolean ascii = false; // true = AsciiView, false = GuiView

    System.out.println("Aftab Shapno");
    System.out.println("CS2800 Coursework 2 Calculator");
    CalcFactory factory = new CalcFactory();

    // checks if console available
    if (System.console() != null) {
      ascii = true;
    }

    view = factory.getView(ascii); // gets view
    root = factory.getRoot(); // gets the root node

    new CalcController(view);

    if (ascii) {
      ((AsciiView) view).menu();
      System.exit(0); // exit app
    } else {
      Application.launch(args); // launch app
    }
  }

  /**
   * Sets up and launches GUI.
   *
   * @param primaryStage - primaryStage
   */
  public void start(Stage primaryStage) {
    try {
      Scene scene = new Scene(root, 419, 320);
      scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
      primaryStage.setTitle("CS2800 CW2 calculator");
      primaryStage.setScene(scene);
      primaryStage.show();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
