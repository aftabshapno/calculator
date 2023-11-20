package calculator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.EmptyStackException;
import org.junit.Test;


/**
 * Unit tests for testing the StrStack class.
 *
 * @author Aftab Shapno.
 *
 */

public class TestStrStack {

  StrStack strStack = new StrStack();

  /**
   * Test 1 - push a string onto stack.
   */
  @Test
  public void testPushOperation() {
    strStack.push("Testing string to push to stack"); // push string to the stack
    // check if the stack is empty
    // it should not empty because a string has been pushed to the stack
    assertFalse(strStack.isEmpty()); 
  }
  
  /**
   * Test 2 - pop string off stack.
   */
  @Test
  public void testPopOperation() throws BadTypeException, EmptyStack {
    strStack.push("Test String"); // push string to the top of the stack
    strStack.pop(); // pop string off the stack
    assertTrue(strStack.isEmpty()); // stack should be empty now
  }
  
  /**
   * Test 3 - check exception handling.
   */
  @Test
  public void testEmptyStack() throws BadTypeException, EmptyStack {
    try {
      // try to pop a string off the stack 
      // doing this should raise an exception as stack is empty
      strStack.pop(); 
    } catch (EmptyStackException e) {
      // display error message (for indicating that stack is empty)
      System.out.println("Stack is empty.");
    }
  }
  
  /**
   * Test 4 - push a value to the stack, then pop it off to see if they are the same.
   */
  @Test
  public void testPushPop() throws EmptyStackException, BadTypeException, EmptyStack {
    strStack.push("Testing push string to stack"); // push a string on top of the stack
    // compare the string to verify that it is the same
    assertEquals("Testing push string to stack", strStack.pop()); 
  }

}
