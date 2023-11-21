package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit testing for RevPolishCalc class.
 *
 * @author Aftab Shapno.
 *
 */

public class TestRevPolishCalc {

  RevPolishCalc revPolishCalc = new RevPolishCalc();
  float output;

  /**
   * Test 1 - subtraction.
   */
  @Test
  public void testMinus() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "5 2 -"
    output = revPolishCalc.evaluate("5 2 -");
    
    // check if output value = 3.0
    assertEquals(output, 3.0f, 0.0001);
  }
  
  /**
   * Test 2 - addition.
   */
  @Test
  public void testPlus() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "1 3 +"
    output = revPolishCalc.evaluate("1 3 +");
    
    // check if output value = 4.0
    assertEquals(output, 4.0f, 0.0001);
  }

  /**
   * Test 3 - division.
   */
  @Test
  public void testDivide() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "7 2 /"
    output = revPolishCalc.evaluate("7 2 /");
    
    // check if output value = 3.5
    assertEquals(output, 3.5f, 0.0001);
  }
  
  /**
   * Test 4 - multiplication.
   */
  @Test
  public void testMultiply() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "2 7 *"
    output = revPolishCalc.evaluate("2 7 *");
    
    // check if output value = 14.0
    assertEquals(output, 14.0f, 0.0001);
  }

  /**
   * Test 5 - complex expressions that include floating point numbers.
   */
  @Test
  public void testComplex() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "10.5 3.0 1 1 + * /"
    output = revPolishCalc.evaluate("10.5 3.0 1 1 + * /");
    
    // check if output value = 1.75
    assertEquals(output, 1.75f, 0.0001);
  }
  
  /**
   * Test 6 - complex expressions that include multiple operators.
   */
  @Test
  public void testMulti() throws InvalidExpression, BadTypeException, EmptyStack {
    // store evaluated expression "7 3 3 + -"
    output = revPolishCalc.evaluate("7 3 3 + -");
    
    // check if output value = 1.0
    assertEquals(output, 1.0f, 0.0001);
  }

}
