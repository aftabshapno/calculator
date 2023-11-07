package calculator;

import java.util.Objects;

/**
 * Entry class.
 * The purpose of this class is to store an input expression.
 *
 * @author Aftab Shapno.
 * 
 */

public class Entry {
  private float number; // float number used in calculation
  private Symbol other; // arithmetic operator
  private String str; // expression to be evaluated
  private Type type; // data type


  /**
   * Initialises Entry object with a numeric value.
   *
   * @param value To store a number in the calculation.
   */
  public Entry(float value) {
    super(); // initialise attributes in the superclass

    this.number = value; // set number attribute to the passed value
    this.other = Symbol.INVALID; // set value to INVALID
    this.str = null; // set value to NULL
    this.type = Type.NUMBER; // set value to NUMBER
  }

  /**
   * Initialises Entry object with an operator used in the calculation.
   *
   * @param which Used to store the mathematical operator.
   */
  public Entry(Symbol which) {
    super(); // initialise attributes in the superclass

    this.number = 0.0f; // set value to 0.0
    this.other = which; // set the passed value of which to other
    this.str = null; // set value to NULL
    this.type = Type.SYMBOL; // set value to SYMBOL
  }

  /**
   * Initialise Entry object with a string to represent the expression.
   *
   * @param s To store the input expression.
   */
  public Entry(String s) {
    super(); // initialise attributes in the superclass

    this.number = 0.0f; // set value to 0.0
    this.other = Symbol.INVALID; // set value to INVALID
    this.str = s; // set str to the passed value s
    this.type = Type.STRING; // set value to STRING
  }

  /**
   * Gets data type of the user input.
   *
   * @return type To represent the data type of the entry.
   */
  public Type getType() {
    return type;
  }

  /**
   * Gets the value of number attribute. 
   *
   * @return number To represent the numeric input.
   * @throws BadTypeException Thrown if data is of incorrect type.
   */
  public float getValue() throws BadTypeException {
    if (this.type != Type.NUMBER) { // exception will be thrown if type is not a NUMBER
      throw new BadTypeException("Bad Data Type - data must be a float");
    }
    return number;
  }

  /**
   * Gets the symbol used in the calculation. 
   *
   * @return other To represent the operator.
   * @throws BadTypeException Thrown if data is of incorrect type.
   */
  public Symbol getSymbol() throws BadTypeException {
    if (this.type != Type.SYMBOL) { // exception will be thrown if type is not a SYMBOL
      throw new BadTypeException("Bad Data Type - data must be a symbol");
    }
    return other;
  }

  /**
   * Gets the string expression used in the calculation.
   *
   * @return str To represent the entered expression.
   * @throws BadTypeException Thrown if data is of incorrect type.
   */
  public String getString() throws BadTypeException {
    if (this.type != Type.STRING) { // exception will be thrown if type is not a STRING
      throw new BadTypeException("Bad Data Type - data must be a string");
    }
    return str;
  }

  /**
   * Generation of hash code to match a string.
   */
  @Override
  public int hashCode() {
    return Objects.hash(number, type);
  }

  /**
   * Test the equality of objects. 
   * Objects are only equal if they have the same type and value.
   */
  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    Entry other = (Entry) obj;
    return Float.floatToIntBits(number) == Float.floatToIntBits(other.number) && type == other.type;
  }

}