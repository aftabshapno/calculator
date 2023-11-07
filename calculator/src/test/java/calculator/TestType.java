package calculator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for Type Class.
 *
 * @author Aftab Shapno.
 * 
 */
public class TestType {

  private Type[] dataType; // create array to hold enum values

  /**
   * Initialise the array (dataType).
   *
   * @throws java.lang.Exception in the event of an exception.
   */
  @Before
  public void setUp() throws Exception {
    dataType = new Type[4]; // create array object for storing the enums

    dataType[0] = Type.NUMBER;
    dataType[1] = Type.SYMBOL;
    dataType[2] = Type.STRING;
    dataType[3] = Type.INVALID;
  }

  /**
   * Test 1 - check if NUMBER is assigned to array position 0.
   */
  @Test
  public void testNumber() {
    assertEquals(dataType[0], Type.NUMBER);
  }

  /**
   * Test 2 - check if SYMBOL is assigned to array position 1.
   */
  @Test
  public void testSymbol() {
    assertEquals(dataType[1], Type.SYMBOL);
  }

  /**
   * Test 3 - check if STRING is assigned to array position 2.
   */
  @Test
  public void testString() {
    assertEquals(dataType[2], Type.STRING);
  }

  /**
   * Test 4 - check if INVALID is assigned to array position 3.
   */
  @Test
  public void testInvalid() {
    assertEquals(dataType[3], Type.INVALID);
  }

  /**
   * Test 5 - conversion of NUMBER to a string.
   */
  @Test
  public void testToString() {
    assertEquals("NUMBER", Type.NUMBER.toString());
  }

  /**
   * Test 6 - check NUMBER is not null.
   */
  @Test
  public void testNullNumber() {
    assertNotNull(Type.valueOf("NUMBER"));
  }

  /**
   * Test 7 - check if first element in the array is of type NUMBER.
   */
  @Test
  public void testNumberValue() {
    assertEquals(Type.values()[0], Type.NUMBER);
  }
}