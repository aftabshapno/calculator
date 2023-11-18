package calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for testing the NumStack class.
 *
 * @author Aftab Shapno.
 *
 */

public class TestNumStack {

  NumStack numStack = new NumStack();
  Stack stack = numStack.getStack();

  /**
   * Test 1 - push a float number onto the stack.
   */
  @Test
  public void testPush() {
    numStack.push(7.3f); // push 7.3 on the stack
    assertEquals(1, stack.size());
  }

  /**
   * Test 2 - pop a float number off the stack.
   *
   * @throws EmptyStack when stack is empty.
   * @throws BadTypeException when data type does not match floating point type.
   */
  @Test
  public void testPop() throws EmptyStack, BadTypeException {
    numStack.push(7.3f); // push 7.3 on the stack
    numStack.pop(); // pop 7.3 off the stack
    assertEquals(0, stack.size()); // expected size of stack is 0
  }

  /**
   * Test 3 - check if the value removed is as expected.
   *
   * @throws EmptyStack when stack is empty.
   * @throws BadTypeException when type does not match floating point type.
   */
  @Test
  public void testStackValue() throws EmptyStack, BadTypeException {
    numStack.push(7.3f);
    assertEquals(7.3f, numStack.pop(), 0.0001);
  }

}