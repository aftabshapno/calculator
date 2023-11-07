package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for the Entry class. 
 *
 * @author Aftab Shapno.
 *
 */
public class TestEntry {

  private Entry entry; // store attributes of the Entry class
  private Symbol plus = Symbol.PLUS; // variable to store PLUS operator
  private Symbol minus = Symbol.MINUS; // variable to store MINUS operator

  /**
   * Test 1 - Test String input.
   * Retrieve passed expression with getString() method. 
   * If not a string, catch exception.
   */
  @Test
  public void testString() {
    entry = new Entry("3 1 +"); // create entry object and set string value
    try {
      assertEquals("3 1 +", entry.getString());
    } catch (BadTypeException e) {
      System.out.println("Invalid type. Expected String");
    }
  }

  /**
   * Test 2 - Test Symbol input.
   * Retrieve plus symbol with getSymbol() method. 
   * If not a symbol, catch exception.
   */
  @Test
  public void testSymbol() {
    entry = new Entry(plus); // create entry object and set to PLUS
    try {
      assertEquals(plus, entry.getSymbol());
    } catch (BadTypeException e) {
      System.out.println("Invalid type. Expected Symbol");
    }
  }

  /**
   * Test 3 - Test getType() to retrieve a NUMBER.
   */
  @Test
  public void testTypeNumber() {
    entry = new Entry(90.3f); // create entry object and set a floating point number
    assertEquals(Type.NUMBER, entry.getType());
  }

  /**
   * Test 4 - Test getType() to retrieve a STRING.
   */
  @Test
  public void testTypeString() {
    entry = new Entry("9 1 +"); // create entry object and assign a string expression
    assertEquals(Type.STRING, entry.getType());
  }
  
  /**
   * Test 5 - Test getType() to retrieve a SYMBOL.
   */
  @Test
  public void testTypeSymbol() {
    entry = new Entry(minus); // create an entry object and assign to MINUS
    assertEquals(Type.SYMBOL, entry.getType());
  }

  /**
   * Test 6 - Test numeric value input.
   * Reads float value with .getValue() method. 
   * Catch exceptions if not numeric.
   */
  @Test
  public void testNumber() {
    entry = new Entry(33.5003f); // create an entry object and assign to a float
    try {
      assertEquals(33.5003f, entry.getValue(), 0.0001);
    } catch (BadTypeException e) {
      System.out.println("Invalid type. Expected Number");
    }
  }
    
}