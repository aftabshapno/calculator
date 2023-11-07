package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the Stack class.
 *
 * @author Aftab Shapno.
 *
 */
public class TestStack {
  Stack stack = new Stack(); // stack object to store entries
  String[] entry = new String[10]; // array to store the list of entries (for testing)

  /**
   * Initialise entries before testing.
   *
   * @throws Exception
   *
   */
  @Before
  public void setUp() throws Exception {
    entry[0] = "5";
    entry[1] = "3";
    entry[2] = "1";
    entry[3] = "+";
    entry[4] = "*";
  }

  /**
   * Test 1 - test pop operation by pushing 5 onto the stack and then popping it. 
   * Expected size of stack = 0.
   */
  @Test
  public void testPop() {
    Entry e = new Entry(Float.parseFloat(entry[0])); 
    stack.push(e);
    stack.pop();
    assertEquals(0, stack.size());
  }
  
  /**
   * Test 2 - test push operation by pushing the number 5 on the stack. 
   * Expected size of stack = 1.
   */
  @Test
  public void testPush() {
    Entry e = new Entry(Float.parseFloat(entry[0])); 
    stack.push(e);
    assertEquals(1, stack.size());
  }

  /**
   * Test 3 - testing multiple push operations.
   * Push different elements onto the stack and then confirm the stack size.
   */
  @Test
  public void testMultiplePush() {
    Entry e0 = new Entry(Float.parseFloat(entry[0]));
    Entry e1 = new Entry(Float.parseFloat(entry[1]));
    Entry e2 = new Entry(Float.parseFloat(entry[2]));
    Entry e3 = new Entry(entry[3]);
    Entry e4 = new Entry(entry[4]);

    stack.push(e0);
    stack.push(e1);
    stack.push(e2);
    stack.push(e3);
    stack.push(e4);
    
    assertEquals(5, stack.size());
  }

  /**
   * Test 4 - test top operation by pushing 3 onto the stack and then reading it. 
   * Expected size of stack = 1.
   */
  @Test
  public void testTop() {
    Entry e = new Entry(Float.parseFloat(entry[1])); 
    stack.push(e);
    stack.top();
    assertEquals(1, stack.size());
  }

  /**
   * Test 5 - confirm if the value is stored correctly.
   * Push number 5 onto the stack and then pop it off.
   * Confirm if the value is stored correctly.
   */
  @Test
  public void testPopValue() {
    Entry e = new Entry(Float.parseFloat(entry[0]));
    stack.push(e);
    Entry e0 = stack.pop();
    try {
      assertEquals(5.0, e0.getValue(), 0.0001);
    } catch (BadTypeException e1) {
      System.out.println("Bad type. Expected Number.");
    }
  }

}
