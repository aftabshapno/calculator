package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for testing StandardCalc class.
 *
 * @author Aftab Shapno
 *
 */
public class TestStandardCalc {
  
  StandardCalc standardCalc = new StandardCalc();
  float output;

  /**
   * Test 1 - performing subtraction.
   */
  @Test
  public void testMinus() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "10 - 7"
    output = standardCalc.evaluate("10 - 7");
    
    // check if output = 3.0
    assertEquals(output, 3.0f, 0.0001);
  }
  
  /**
   * Test 2 - performing addition.
   */
  @Test
  public void testPlus() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "7 + 3"
    output = standardCalc.evaluate("7 + 3");
    
    // check if output = 10.0
    assertEquals(output, 10.0f, 0.0001);
  }

  /**
   * Test 3 - performing division.
   */
  @Test
  public void testDivide() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "3 / 2"
    output = standardCalc.evaluate("3 / 2");
    
    // check if output = 1.5
    assertEquals(output, 1.5f, 0.0001);
  }
  
  /**
   * Test 4 - performing multiplication.
   */
  @Test
  public void testMultiply() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "5 * 2"
    output = standardCalc.evaluate("5 * 2");
    
    // check if output = 10.0
    assertEquals(output, 10.0f, 0.0001);
  }
  
  /**
   * Test 5 - expressions that have brackets.
   */
  @Test
  public void testBrackets() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "(10.3 - 9.3) * (5.0 - 3.0) * 5.0 * 1.0 + 3"
    output = standardCalc.evaluate("(10.3 - 9.3) * (5.0 - 3.0) * 5.0 * 1.0 + 3");
    
    // check if output = 13.0
    assertEquals(output, 13.0f, 0.0001);
  }

  /**
   * Test 6 - complex expressions that include multiple operators.
   */
  @Test
  public void testComplex() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "9.3 / 2 * 3.5 + 2.5 - 5 * 0.5 / 2 - 5.0"
    output = standardCalc.evaluate("9.3 / 2 * 3.5 + 2.5 - 5 * 0.5 / 2 - 5.0");
    
    // check if output = 12.525
    assertEquals(output, 12.525f, 0.0001);
  }

  /**
   * Test 7 - division by 0.
   */
  @Test
  public void testZero() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "3 / 0"
    output = standardCalc.evaluate("3 / 0");
    
    // check if output = positive infinity
    assertEquals(output, Double.POSITIVE_INFINITY, 0.0001);
  }
  
  /**
   * Test 8 - expressions with spacing.
   */
  @Test
  public void testSpaces() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "3 + 3 + 5"
    output = standardCalc.evaluate("3   +    3  +  5");
    
    // check if output = 11.0
    assertEquals(output, 11.0f, 0.0001);
  }

  /**
   * Test 9 - error handling.
   */
  @Test(expected = NumberFormatException.class)
  public void testStringInput() throws InvalidExpression, BadTypeException, EmptyStack {
    // check if output is invalid
    standardCalc.evaluate("djgjfkg94@dsdf");
  }

}
