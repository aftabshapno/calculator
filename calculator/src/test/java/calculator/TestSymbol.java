package calculator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the Symbol class.
 *
 * @author Aftab Shapno.
 *
 */
public class TestSymbol {
  Symbol[] symbol; // array to hold enum values
  
  /**
   * Initialise and populate array before tests take place.
   *
   * @throws java.lang.Exception in the event of an exception.
   */
  @Before
  public void setUp() throws Exception {
    symbol = new Symbol[7]; // Define array to store the math symbols

    // assign values to array elements
    symbol[0] = Symbol.RIGHTBRACKET;
    symbol[1] = Symbol.LEFTBRACKET;
    symbol[2] = Symbol.MINUS;
    symbol[3] = Symbol.PLUS;
    symbol[4] = Symbol.DIVIDE;
    symbol[5] = Symbol.TIMES;
    symbol[6] = Symbol.INVALID;
  }


  /**
   * Test 1 - check to see if RIGHTBRACKET has been assigned to symbol[0].
   */
  @Test
  public void testRightBracket() {
    assertEquals(symbol[0], Symbol.RIGHTBRACKET);
  }
  
  /**
   * Test 2 - check to see if LEFTBRACKET has been assigned to symbol[1].
   */
  @Test
  public void testLeftBracket() {
    assertEquals(symbol[1], Symbol.LEFTBRACKET);
  }

  /**
   * Test 3 - check to see if TIMES has been assigned to symbol[5].
   */
  @Test
  public void testTimes() {
    assertEquals(symbol[5], Symbol.TIMES);
  }

  /**
   * Test 4 - check to see if DIVIDE has been assigned to symbol[4].
   */
  @Test
  public void testDivide() {
    assertEquals(symbol[4], Symbol.DIVIDE);
  }

  /**
   * Test 5 - check to see if MINUS has been assigned to symbol[2].
   */
  @Test
  public void testMinus() {
    assertEquals(symbol[2], Symbol.MINUS);
  }
  
  /**
   * Test 6 - check to see if PLUS has been assigned to symbol[3].
   */
  @Test
  public void testPlus() {
    assertEquals(symbol[3], Symbol.PLUS);
  }

  /**
   * Test 7 - check to see if INVALID has been assigned to symbol[6].
   */
  @Test
  public void testInvalid() {
    assertEquals(symbol[6], Symbol.INVALID);
  }
  
  /**
   * Test 8 - check if first element of array is LEFTBRACKET.
   */
  @Test
  public void testLeftBracketValue() {
    assertEquals(Symbol.values()[0], Symbol.LEFTBRACKET);
  }
  
  /**
   * Test 9 - check if LEFTBRACKET is not null.
   */
  @Test
  public void testNullLeftBracket() {
    assertNotNull(Symbol.valueOf("LEFTBRACKET"));
  }
  
}
