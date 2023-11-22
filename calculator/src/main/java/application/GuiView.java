package application;

import calculator.CalcType;
import java.util.function.Consumer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;

/**
 * GuiView.
 *
 * @author Aftab Shapno (adapted from code by Dave Cohen)
 */
public class GuiView implements ViewInterface {

  /**
   * Notifies state of calcButton changes.
   *
   * @param f - type Observer
   */
  public void addCalcObserver(Observer f) {
    calcButton.setOnAction(new EventHandler<ActionEvent>() {

      @Override
        public void handle(ActionEvent event) {
        f.notifyObservers();
      }
    });
  }

  /**
   * Notifies state of the radio button changes.
   *
   * @param l - type Consumer
   */
  @Override
  public void addTypeObserver(Consumer<CalcType> l) {
    radioButtonGroup.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
      @Override
      public void changed(ObservableValue<? extends Toggle> observable, Toggle from, Toggle to) {
        l.accept(to == infixButton ? CalcType.INFIX : CalcType.REVERSEPOLISH);
      }
    });
  }

  /**
   * Returns the expression.
   *
   * @return expression - type String
   */
  public String getExpression() {
    return exprText.getText();
  }

  /**
   * Sets the answer in the resultLabel.
   *
   * @param a - type String (result)
   */
  public void setAnswer(String a) {
    resultLabel.setText(a);
  }

  /**
   * Sets the error text in errorLabel.
   *
   * @param err - type String (error)
   */
  public void setError(String err) {
    errorLabel.setText(err);
  }

  /**
   * Sets the mode text in modeLabel.
   *
   * @param mode - type String (current mode)
   */
  public void setMode(String mode) {
    modeLabel.setText(mode);
  }

  /**
   * Initialises buttons and sets the Reverse Polish calculator to default.
   */
  @FXML
  private void initialize() {
    infixButton.setToggleGroup(radioButtonGroup); // option: infix calculator
    revpolishButton.setToggleGroup(radioButtonGroup); // option: reverse polish calculator
    revpolishButton.setSelected(true); // set reverse polish as default
  }

  @FXML
    // fx:id="calcButton"
    private Button calcButton = new Button(); // Injected value by FXMLLoader

  @FXML
  // fx:id="infixButton"
  private RadioButton infixButton = new RadioButton(); // Injected value by FXMLLoader

  @FXML
  // fx:id="radioButtonGroup"
  private ToggleGroup radioButtonGroup = new ToggleGroup(); // Injected value by FXMLLoader

  @FXML
  // fx:id="revpolishButton"
  private RadioButton revpolishButton = new RadioButton(); // Injected value by FXMLLoader

  @FXML
  // fx:id="exprText"
  private TextField exprText = new TextField(); // Injected value by FXMLLoader

  @FXML
  // fx:id="resultLabel"
  private Label resultLabel = new Label(); // Injected value by FXMLLoader

  @FXML
  // fx:id="errorLabel" - Hidden in the view
  private Label errorLabel = new Label(); // Injected value by FXMLLoader

  @FXML
  // fx:id="modeLabel"
  private Label modeLabel = new Label(); // Injected value by FXMLLoader
  
}